package dev.isxander.controlify

plugins {
    `java-library`
    id("dev.isxander.modstitch.base")
    `maven-publish`
    signing
    id("dev.isxander.secrets")
}

modstitch.apply {
    minecraftVersion = mcVersion

    parchment {
        propMap("parchment.version") { mappingsVersion = it }
        propMap("parchment.minecraft") { minecraftVersion = it }
    }

    metadata {
        fun prop(property: String, block: (String) -> Unit) {
            propMap(property, ifNull = {""}) { block(it) }
        }

        modVersion = "${project.modVersion}+${stonecutter.current.project}"
        modGroup = "dev.isxander"
        modLicense = "LGPL-3.0-or-later"
        modAuthor = "isXander"
        prop("modDescription") { modDescription = it }

        prop("packFormat") { replacementProperties.put("pack_format", it) }
        prop("githubProject") { replacementProperties.put("github", it) }
        prop("meta.mcDep") { replacementProperties.put("mc", it) }
        prop("meta.loaderDep") { replacementProperties.put("loaderVersion", it) }
        replacementProperties.put("java", prop("meta.java") ?: "21")
    }

    moddevgradle {
        propMap("deps.neoForge") { neoForgeVersion = it }
        propMap("deps.forge") { forgeVersion = it }

        defaultRuns()
    }
}

repositories {
    strictMaven("https://maven.terraformersmc.com") {
        includeGroupAndSubgroups("com.terraformersmc")
    }
    strictMaven("https://maven.quiltmc.org/repository/release") {
        includeGroupAndSubgroups("org.quiltmc")
    }
    maven("https://maven.isxander.dev/releases")
    maven("https://api.modrinth.com/maven")
}

val runProdClient by tasks.registering {
    group = "controlify/versioned"
    dependsOn("runClient")
}

val productionMods: Configuration by configurations.creating {
    isTransitive = false
}

java {
    withSourcesJar()
    withJavadocJar()
}

sourceSets {
    named("main") {
        java.setSrcDirs(listOf(layout.buildDirectory.dir("generated/stonecutter/main/java")))
    }
}
tasks.javadoc {
    isFailOnError = false
}

/*
Setup stonecutter for the project.
 */
stonecutter.apply {
    constants {
        put("fabric", false)
        put("neoforge", modstitch.isModDevGradleRegular)
        put("mod_menu", false)
        put("intermediary_lambdas", false)
        put("immediately_fast", isPropDefined("deps.immediatelyFast"))
        put("iris", isPropDefined("deps.iris"))
        put("sodium", isPropDefined("deps.sodium"))
        put("simple_voice_chat", isPropDefined("deps.simpleVoiceChat"))
        put("reeses_sodium_options", isPropDefined("deps.reesesSodiumOptions"))
        put("fancy_menu", isPropDefined("deps.fancyMenu"))

        put("unobf", eval(current.version, ">=26"))
    }

    replacements {
        string {
            direction = eval(current.version, ">=26")
            replace("GuiGraphics", "GuiGraphicsExtractor")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("GuiGraphicsExtractorMixin", "GuiGraphicsMixin")
        }
        string {
            direction = eval(current.version, ">=1.21.11")
            replace("ResourceLocation", "Identifier")
        }
        string {
            direction = eval(current.version, ">=1.21.11")
            replace("import net.minecraft.Util;", "import net.minecraft.util.Util;")
        }
    }
}

tasks.named<ProcessResources>("generateModMetadata") {
    eachFile {
        // don't include photoshop files for the textures for development
        if (name.endsWith(".psd")) {
            exclude()
        }
    }
}

val signingKeyProvider = secrets.gradleProperty("signing.secretKey")
val signingPasswordProvider = secrets.gradleProperty("signing.password")
// not configuration cache friendly, but neither is the whole of signing plugin
// this plugin does not support lazy configuration of signing keys
gradle.taskGraph.whenReady {
    val willSign = allTasks.any { it.name.startsWith("sign") }
    if (willSign) {
        signing {
            val signingKey = signingKeyProvider.orNull
            val signingPassword = signingPasswordProvider.orNull

            isRequired = signingKey != null && signingPassword != null
            if (isRequired) {
                useInMemoryPgpKeys(signingKey, signingPassword)
            } else {
                logger.error("Signing keys not found; skipping signing!")
            }
        }
    }
}

// fix stonecutterGenerate task dependencies
tasks.named<ProcessResources>("generateModMetadata") {
    duplicatesStrategy = DuplicatesStrategy.INCLUDE
    dependsOn("stonecutterGenerate")
}
modstitch.moddevgradle {
    modstitch.onEnable {
        tasks.named("createMinecraftArtifacts") {
            dependsOn("stonecutterGenerate")
        }
    }
}
