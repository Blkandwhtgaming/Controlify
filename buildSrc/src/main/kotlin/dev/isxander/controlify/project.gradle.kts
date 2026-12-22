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
        if (mcVersion == "26.4") {
            java.exclude(
                "**/controllermanager/GLFWControllerManager.java",
                "**/driver/glfw/**",
                "**/mixins/core/GLXMixin.java",
                "**/mixins/core/KeyboardHandlerMixin.java",
                "**/mixins/core/MouseHandlerMixin.java"
            )
        }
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
            replace("GuiGraphics ", "GuiGraphicsExtractor ")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("import net.minecraft.client.gui.GuiGraphics;", "import net.minecraft.client.gui.GuiGraphicsExtractor;")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("GuiGraphics graphics", "GuiGraphicsExtractor graphics")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("GuiGraphics guiGraphics", "GuiGraphicsExtractor guiGraphics")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("import net.minecraft.client.gui.GuiGraphicsExtractor;", "import net.minecraft.client.gui.GuiGraphicsExtractor;")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("GuiGraphicsExtractorMixin", "GuiGraphicsMixin")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("net.minecraft.client.gui.render.state.", "net.minecraft.client.renderer.state.gui.")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("net.minecraft.client.renderer.RenderPipelines", "net.minecraft.client.renderer.pipeline.RenderPipelines")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("renderItem(", "item(")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("RenderPipelines.GUI_TEXTURED", "GuiPipeline.TEXTURED")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("RenderPipelines.GUI", "GuiPipeline.DEFAULT")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("RenderPipeline pipeline,", "GuiPipeline pipeline,")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("com.mojang.blaze3d.pipeline.RenderPipeline", "net.minecraft.client.gui.GuiPipeline")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("Gui.getMobEffectSprite", "Hud.getMobEffectSprite")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("import net.minecraft.client.gui.Gui;", "import net.minecraft.client.gui.Hud;")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("getGuiGraphicsExtractor", "getGuiGraphics")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("public void render(GuiGraphics ", "public void extractRenderState(GuiGraphics ")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("public void render(@NotNull GuiGraphics ", "public void extractRenderState(@NotNull GuiGraphics ")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("public void renderBackground(GuiGraphics ", "public void extractBackground(GuiGraphics ")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("drawCenteredString(", "centeredText(")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("drawString(", "text(")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("renderOutline(", "outline(")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("public NarrationPriority narrationPriority() {", "public NarrationPriority narrationPriority(net.minecraft.client.gui.narration.NarrationTrigger trigger) {")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("mc.screen", "mc.gui.screen()")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("minecraft.screen", "minecraft.gui.screen()")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("Minecraft.getInstance().screen", "Minecraft.getInstance().gui.screen()")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("public void render(GuiGraphicsExtractor", "public void extractRenderState(GuiGraphicsExtractor")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("public void renderBackground(GuiGraphicsExtractor", "public void extractBackground(GuiGraphicsExtractor")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("graphics.drawString(", "graphics.text(")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("graphics.drawCenteredString(", "graphics.centeredText(")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("Mth.clamp(", "Math.clamp(")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("protected void drawValueText(GuiGraphicsExtractor", "protected void extractValueText(GuiGraphicsExtractor")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("minecraft.setScreen(", "minecraft.gui.setScreen(")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("Minecraft.getInstance().setScreen(", "Minecraft.getInstance().gui.setScreen(")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("minecraft.getOverlay()", "minecraft.gui.overlay()")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("minecraft.isSingleplayer()", "minecraft.hasSingleplayerServer()")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("mc.screen", "mc.gui.screen()")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("Minecraft.getInstance().screen", "Minecraft.getInstance().gui.screen()")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("net.minecraft.client.gui.Gui;", "net.minecraft.client.gui.Hud;")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("@Mixin(Gui.class)", "@Mixin(Hud.class)")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("net.minecraft.world.inventory.ClickType", "net.minecraft.world.inventory.ClickAction")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("ClickType ", "ClickAction ")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("net.minecraft.commands.SharedSuggestionProvider", "net.minecraft.commands.suggestions.SharedSuggestionProvider")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("net.minecraft.commands.synchronization.SuggestionProviders", "net.minecraft.commands.suggestions.SuggestionProviders")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("commands.suggestions.SharedSuggestionProvider", "commands.SharedSuggestionProvider")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("net.minecraft.client.gui.screens.recipebook.RecipeBookTabButton", "net.minecraft.client.gui.components.ItemTabButton")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("RecipeBookTabButton", "ItemTabButton")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("net.minecraft.client.gui.font.TextFieldHelper", "net.minecraft.client.gui.components.MultilineTextField")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("import org.lwjgl.glfw.GLFW;", "// GLFW removed in Minecraft 26.4")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("import static org.lwjgl.glfw.GLFW.*;", "// GLFW wildcard import removed in Minecraft 26.4")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("org.lwjgl.glfw.GLFW.GLFW_KEY_ENTER", "org.lwjgl.sdl.SDLKeycode.SDLK_RETURN")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("GLFW.GLFW_KEY_ENTER", "SDLKeycode.SDLK_RETURN")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("GLFW.GLFW_KEY_LEFT_SHIFT", "SDLKeycode.SDLK_LSHIFT")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("GLFW.GLFW_KEY_RIGHT", "SDLKeycode.SDLK_RIGHT")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("GLFW.GLFW_KEY_LEFT", "SDLKeycode.SDLK_LEFT")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("GLFW.GLFW_KEY_RIGHT_SHIFT", "SDLKeycode.SDLK_RSHIFT")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("minecraft.screen", "minecraft.gui.screen()")
        }
        string {
            direction = eval(current.version, ">=26")
            replace("Minecraft.getInstance().screen", "Minecraft.getInstance().gui.screen()")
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

tasks.named<ProcessResources>("processResources") {
    inputs.property("mcVersion", mcVersion)
    val excludedMixinEntries = if (mcVersion == "26.4") {
        setOf(
            "core.GLXMixin",
            "core.KeyboardHandlerMixin",
            "core.MouseHandlerMixin",
            "feature.patches.keymessages.DemoIntroScreenMixin",
            "feature.screenop.impl.container.MerchantScreenMixin",
            "feature.ui.AbstractSelectionListAccessor",
        )
    } else {
        setOf(
            "feature.screenop.impl.container.SlotWidgetAccessor",
            "feature.screenop.impl.container.SlotWidgetMixin",
        )
    }
    inputs.property("excludedMixinEntries", excludedMixinEntries.sorted().joinToString(","))
    if (excludedMixinEntries.isNotEmpty()) {
        filesMatching("controlify.mixins.json") {
            filter { line: String ->
                val mixinEntry = line.trim().removeSuffix(",").removeSurrounding("\"")
                if (mixinEntry in excludedMixinEntries) null else line
            }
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
