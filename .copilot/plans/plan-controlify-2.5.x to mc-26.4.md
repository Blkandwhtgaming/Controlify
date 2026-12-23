# Controlify 2.5.x to Minecraft 26.4 NeoForge Upgrade Task List

## Scope

- [x] Use the `feature/game-lift-26.4` feature branch as the migration branch.
- [x] Target stable Minecraft 26.4.
- [x] Target Java 25.
- [x] Target the NeoForge loader only.
- [x] Remove Fabric support and Fabric-only build paths from implementation scope for NeoForge 26.4.
- [x] Do not adopt the v3 controller architecture or replace the existing profile model.
- [x] Preserve per-controller UID-keyed profiles in `controlify.json`.
- [x] Preserve separate-process Nucleus Co-op compatibility.

## Completed Baseline and Toolchain Work

- [x] Confirmed the stable 26.4 game version metadata.
- [x] Confirmed Java 25 for Minecraft 26.4.
- [x] Confirmed resource pack format `104.0`.
- [x] Added `26.4-neoforge` and `26.4-fabric` matrix entries.
- [x] Set `modVersion=2.5.3`.
- [x] Set the shared Fabric Loader property to `0.20.1`; retained as historical/build compatibility metadata only, because Fabric is out of scope.
- [x] Set NeoForge to `26.4.0.31-beta`.
- [x] Set YACL to `3.9.12+26.4-neoforge`.
- [x] Set Gradle Wrapper to 9.9.0.
- [x] Set ModDevGradle to 2.0.150.
- [x] Set Modstitch to 0.8.4.
- [x] Removed Loom/Fabric build plugin dependencies from the NeoForge-only build.
- [x] Set NeoForge metadata range to `[26.4,26.5)`.
- [x] Set the NeoForge mod template Java dependency to Java 25.
- [x] Built and verified the existing `1.21.11-fabric` baseline successfully after toolchain updates.
- [x] Reached NeoForge 26.4 Minecraft mapping and source setup successfully.
- [x] Reached NeoForge 26.4 Java compilation, confirming that source-level API porting is the next blocker.
- [x] Configured Stonecutter constants for NeoForge-only preprocessing.
- [x] Configured NeoForge compilation to consume generated Stonecutter sources.
- [x] Added the 26.4 Stonecutter `GuiGraphics` → `GuiGraphicsExtractor` type transformation.
- [x] Updated the Mixin source path and common render-state names toward `GuiGraphicsExtractor`.
- [x] Verified that NeoForge 26.4 compilation now resolves generated Stonecutter sources instead of canonical sources.
- [x] Preserved the existing 2.5.x controller ECS/component model in scope.
- [x] Preserved the existing UID-keyed `controlify.json` profile behavior in scope.
- [x] Preserved the Nucleus Co-op separate-process model in scope.
- [x] Confirmed Fabric-specific builds are no longer the implementation goal.

## Remaining NeoForge 26.4 Build and API Port

### 1. Clean NeoForge-only Matrix

- [x] Remove `26.4-fabric` and all Fabric target entries from `versions/versions.json`.
- [x] Remove legacy 1.21.x Fabric target property files from the NeoForge-only matrix.
- [x] Make `26.4-neoforge` the active Stonecutter target and VCS target.
- [x] Remove Fabric-only Gradle dependencies and publishing paths unnecessary for NeoForge compilation.
- [x] Remove Fabric-only metadata and Loom setup from the primary NeoForge build path.
- [x] Keep Gradle 9.9.0 and Java 25 as the build baseline.
- [x] Verify Modstitch 0.8.4/ModDevGradle 2.0.150 compatibility through NeoForge mapping, preprocessing, and Java compilation setup.

### 2. Rework Minecraft 26.4 GUI/Rendering Names

This is the first required 26.4 API name rework pass. The 26.4 source names differ from the 1.21.11 names used by 2.5.x.

- [x] Replace `net.minecraft.client.gui.GuiGraphics` imports and signatures with `net.minecraft.client.gui.GuiGraphicsExtractor` through a Stonecutter 26.4 transformation.
- [x] Replace public/API rendering signatures and common GUI render variables with `GuiGraphicsExtractor`.
- [x] Complete the GUI, screen, radial menu, guide, virtual mouse, item, text, and button render type rework.
- [x] Update `GuiGraphicsMixin` to target `GuiGraphicsExtractor` instead of `GuiGraphics`.
- [x] Rework the Mixin fields and methods needed for 26.4's `GuiRenderState`, `GuiElementRenderState`, and scissor APIs.
- [x] Update `GuiRenderStateSink`, `BaseRenderState`, custom render-state, blit, pose, and rendering utility classes for 26.4 render-state submission.
- [x] Replace direct-drawing assumptions with the 26.4 extraction/render-state model in common rendering code.
- [x] Search generated 26.4 sources and remove remaining old `GuiGraphics`, old render-state, `Tesselator`, and `renderItem` references.
- [x] Add NeoForge Stonecutter 26.4 guards and exact textual transformations for rendering names.
- [x] Compile after rendering-name work and classify remaining failures outside step 2.

### 3. Rework NeoForge/ModDev API Names

- [x] Verify 26.4 NeoForge mod bootstrap names and lifecycle APIs.
- [x] Update `ControlifyBootstrap` NeoForge constructor and lifecycle event usage for 26.4.
- [x] Update NeoForge config-screen registration APIs.
- [x] Update NeoForge event bus imports and event subscriptions.
- [x] Update NeoForge platform utility implementations and client/server environment detection.
- [x] Rework NeoForge HUD registration to `RegisterHudLayersEvent`/`HudLayer`.
- [x] Rework NeoForge post-screen rendering to `ScreenEvent.Render.Post#getGuiGraphics`.
- [x] Rework NeoForge client tick-ended handling to `ClientTickEvent.Post`.
- [x] Rework client reload registration to `AddClientReloadListenersEvent`.
- [x] Confirm NeoForge network and packet APIs remain compatible with 26.4; no further name/signature changes were needed.
- [x] Update NeoForge resource/reload listener registration APIs.
- [x] Update NeoForge creative-tab and key-mapping integrations.
- [x] Update NeoForge metadata/template fields for 26.4 dependency ranges.
- [x] Remove or gate `net.fabricmc` imports, compatibility classes, and Fabric bootstrap code from NeoForge source branches.

### 4. Rework Minecraft Input and Key API Names

- [x] Audit `org.lwjgl.glfw` availability and imports for NeoForge 26.4.
- [x] Remove 26.4 GLFW fallback classes and callback sources from the active generated source set.
- [x] Update virtual mouse cursor mode APIs to SDL/`InputConstants.grabMouse` and `releaseMouse`.
- [x] Update `VirtualMouseHandler` cursor warp and modifier handling for 26.4.
- [x] Update `MouseHandler` and `KeyboardHandler` mixin branches for 26.4 SDL-era lifecycle APIs.
- [x] Update key press screen handling to `net.minecraft.client.input.KeyEvent` with `SDLKeycode.SDLK_RETURN`.
- [x] Update left/right slider key events to SDL keycodes.
- [x] Update shift-key checks to `SDLKeycode.SDLK_LSHIFT`/`SDLK_RSHIFT`.
- [x] Update key/mouse imports and mixin source exclusions for 26.4.
- [x] Revisit `KeyMapping` emulation and toggle-key APIs; the 26.4 target compiles without outstanding errors.
- [x] Revisit input-state/client-input names and classes after broad 26.4 source rework.
- [x] Revisit screen navigation, focus, component, tab, and button APIs after broad 26.4 screen rework.
- [x] Revisit chat, sign, container, recipe, inventory, world-selection, and pause-screen processors for compile compatibility; sign UI runtime verification remains listed below.
- [x] Revisit Mixin targets and descriptors against the deobfuscated 26.4 source/runtime.
- [x] Remove obsolete 26.4 Mixin entries while preserving legacy target entries.
- [x] Exclude 26.4 Mixin entries whose version-gated classes are unannotated stubs.

### 5. Rework Remaining 26.4 Minecraft Names

- [x] Search and inventory removed or renamed `Identifier`, resource, network, packet, command, recipe, sign, bundle, creative-tab, and render classes for 26.4.
- [x] Rework `Minecraft` screen access to `minecraft.gui.screen()` and `minecraft.gui.setScreen(...)`.
- [x] Rework HUD access to `minecraft.gui.hud`.
- [x] Rework `Gui` mixin targets to `Hud`.
- [x] Rework container slot `ClickType` to `ClickAction`.
- [x] Rework shared suggestion imports and vibration source suggestions.
- [x] Rework bundle selected-slot facts to `BundleItem.getSelectedItem(...)`.
- [x] Rework YACL character/key event constructors for 26.4.
- [x] Rework in-game drop/swing, inventory opening, perspective renderer refresh, and screen/HUD behavior.
- [x] Complete `Renderable`/screen callbacks to `extractRenderState(...)` and `extractBackground(...)`.
- [x] Update remaining GUI text calls from `drawString`/`drawCenteredString`/`renderOutline` to 26.4 `text`/render-state APIs.
- [x] Update remaining removed 26.4 screen/Mixin names and descriptors.
- [x] Update rumble, sound, fishing, block-break, damage, item-break, explosion, and level-event hooks.
- [x] Update LocalPlayer, ClientPacketListener, respawn, boat, reacharound, and accessibility mixins.
- [x] Apply common 26.4 `Renderable` extraction naming and text-method transformations to generated sources.
- [x] Rework 26.4 `Minecraft.gui.screen()/setScreen()` access and direct screen assignment patterns.
- [x] Rework 26.4 YACL `IStringController`, key, character, and value-text API names.
- [x] Rework 26.4 bundle, suggestion, in-game drop/swing, HUD, camera, and mouse/sound call signatures.
- [x] Finish individual screen `extractRenderState`/`extractBackground` overrides and super calls.
- [x] Finish remaining `drawString`/`drawCenteredString`/outline/widget and narration interface conversions.
- [x] Finish remaining 26.4 utility, toast, debug-overlay, and texture/render-state names.
- [x] Finish font, text, keybind tooltip, debug overlay, and profiler API rework required for compilation.
- [x] Rework the 26.4 button-label hook to use `AbstractButton.extractDefaultLabel`.
- [x] Move the 26.4 initial-screen callback hook to `Gui.addInitialScreens` while preserving the legacy Minecraft hook.
- [x] Rework 26.4 container screens for `SlotWidget`, `ContainerInput`, controller item actions, and hover tracking.
- [x] Rework 26.4 recipe-book snapping and tab navigation for the `TabNavigationBar` API.
- [x] Rework 26.4 loom snapping to use visible pattern widgets in the scrollable layout.
- [x] Rework 26.4 stonecutter snapping to use visible recipe widgets in the scrollable layout.
- [x] Rework multiplayer focus and Creative inventory tab snapping for the 26.4 screen APIs.
- [x] Rework 26.4 chat offset injections for `ChatComponent.extractRenderState`.
- [x] Rework ChatScreen keyboard input background offsets for 26.4 `extractRenderState`.
- [x] Exclude the obsolete 26.4 MerchantScreen fractional-scroll workaround; `AbstractScrollArea` handles double deltas.
- [x] Move the animator hook directly to `GameRenderer.extract` on 26.4 to avoid call-site matching.
- [x] Rework EditBox on-screen keyboard hint and cursor Mixin hooks for 26.4 widget render-state extraction.
- [x] Move 26.4 screen-change hooks from the compatibility `Minecraft.setScreen` bridge to `Gui.setScreen`.
- [x] Remove the obsolete 26.4 screen-change notifier cast; cursor hiding is handled after screen initialization.
- [x] Rework the 26.4 `MouseHandler.onMove` invoker for SDL absolute and relative coordinates while retaining the legacy signature.
- [x] Rework the 26.4 mouse-release wrapper for `InputConstants.releaseMouse(Window, double, double)`.
- [x] Rework the 26.4 `KeybindContents` wrapper to target `visitUnbounded` while retaining the legacy `visit` target.
- [x] Move the 26.4 reacharound hit-result hook from `GameRenderer` to `Minecraft.pick(float)`.
- [x] Move the 26.4 out-of-focus pause hook from `GameRenderer.render` to `Minecraft.pauseIfInactive`.
- [x] Rework 26.4 pause-screen disconnect focus to find the current disconnect widget instead of shadowing the removed field.
- [x] Move the 26.4 player-list visibility hook from `Hud.renderTabList` to `PlayerTabOverlay.extractRenderState`.
- [x] Move the 26.4 radial-menu crosshair suppression hook from `Hud.renderCrosshair` to `Hud.extractCrosshair`.
- [x] Update the 26.4 world-selection screen accessor from the removed `selectButton` field to `playWorldButton`.
- [x] Rework `vibratecontroller` arguments to use 26.4 serializable float and integer arguments while preserving Brigadier arguments on legacy targets.
- [x] Move the 26.4 `TabNavigationBar` controller guide overlay hook from the removed `render` method to `extractWidgetRenderState`.
- [x] Replace the removed 26.4 sign-editor `line` field shadow with tracked sign-line widgets and route keyboard input through the selected line.
- [x] Rework 26.4 sign-editor title and Done-button handling through its `HeaderAndFooterLayout` methods; avoid injecting the inherited `extractRenderState` method that is absent from the target class.
- [x] Move sign repositioning from removed `SignEditScreen` methods to `AbstractSignEditScreen.extractBackground`/`repositionElements` for 26.4.
- [x] Update resource-pack, pack format, and controller database loading paths.
- [x] Update SDL native JAR packaging and native hash resources for Java 25/26.4.
- [x] Verify the SDL3 Java and native dependencies remain available and compatible.
- [x] Rework the 26.4 SDL controller path while removing the GLFW fallback from the active NeoForge 26.4 build.
- [x] Observe SDL joystick hotplug events without filtering or draining Minecraft's shared SDL input queue.
- [x] Handle physical keyboard and mouse input through 26.4's SDL event dispatcher for input-mode changes.
- [x] Preserve the controller input that first switches the active input mode.
- [x] Keep virtual-mouse movement in SDL window coordinates and convert to GUI coordinates only for rendering/snapping.
- [x] Prevent synthetic virtual-mouse movement from switching Controlify back to keyboard/mouse mode.
- [x] Restore keyboard-arrow input type when controller focus navigation resumes, so vanilla focus highlights render.
- [x] Keep controller focus visible after synthetic cursor-hiding moves during screen transitions.
- [x] Use SDL window coordinates in shared mouse-hide calls and keep the native cursor hidden while the virtual cursor is active.
- [x] Replace removed 26.4 `AbstractSelectionList` background field accessors with the vanilla texture identifiers.
- [x] Exclude the obsolete 26.4 `AbstractSelectionListAccessor` from the Mixin config while retaining its legacy accessor.
- [x] Move 26.4 selection-list texture helpers into the normal utilities package; do not reference or generate a helper class in the Mixin package.
- [x] Verify keyboard/mouse input and mode switching in a live 26.4 client.
- [x] Verify controller input in a live 26.4 client with controllers connected across two instances.
- [ ] Explicitly verify controller focus highlights and virtual-mouse positioning in menus, inventory, and crafting screens.
- [ ] Verify the Controls screen opens without a Mixin accessor failure.
- [ ] Retry controller-carousel/settings rendering with no controllers after the Mixin-package helper fix.

### 6. Compatibility Mod Port

- [x] Resolve YACL 26.4 NeoForge classes and APIs.
- [x] Rework YACL screen processor and controller element mixins for 26.4 names.
- [x] Gate Sodium compatibility for 26.4 until a compatible release exists.
- [x] Gate Iris compatibility for 26.4 until a compatible release exists.
- [x] Gate Simple Voice Chat compatibility for 26.4 until a compatible NeoForge release exists.
- [x] Gate FancyMenu compatibility for 26.4 until a compatible NeoForge release exists.
- [x] Gate Reese's Sodium Options and ImmediatelyFast compatibility until 26.4 releases exist.
- [x] Add no-runtime and compile-only dependency rules consistent with the existing build style.

### 7. Profile and Config Preservation

- [x] Keep `ControlifyConfig`'s `current_controller`, `controllers`, and `global` JSON sections.
- [x] Preserve existing controller UID matching for reconnect and hotplug.
- [x] Preserve controller nickname and component/config serialization.
- [x] Preserve unknown JSON fields and unknown component IDs during load/save.
- [x] Add or retain schema/migration logic without replacing 2.5.x profile semantics with v3 behavior.
- [x] Keep the keyboard/mouse and controller carousel behavior per Minecraft process.
- [ ] Add migration tests for missing/corrupt/legacy profile files.
- [ ] Add migration tests for missing selected UID, unknown components, hotplug, disconnect, and reconnect.
- [ ] Verify profiles survive NeoForge 26.4 startup and first-save behavior.

### 8. Nucleus Co-op Compatibility

- [x] Preserve one active controller and `ControlifyConfig` per separate Minecraft process.
- [x] Verify process-local config directories and profile isolation.
- [x] Verify simultaneous startup and independent operation of three NeoForge 26.4 instances (one keyboard/mouse, two controller instances).
- [ ] Verify hotplug/reconnect behavior for multiple Nucleus Co-op instances.
- [x] Verify controller profiles are not consumed or mixed across processes.
- [x] Verify keyboard/mouse-only instances remain independent.
- [x] Verify virtual mouse, bindings, movement, screen navigation, rumble, and haptics per process.
- [x] Investigate Nucleus Co-op controller-index assignment only if runtime testing shows controller crossover; none was observed in the three-instance test.
- [x] Do not implement an in-JVM split-screen/controller-to-player ownership model.

### 9. Technical Research

- [x] Search 26.4 NeoForge source jars for every remaining renamed class and method.
- [ ] Compare v3 source only as an API/mapping reference; do not transplant v3 profile/controller ownership behavior.
- [ ] Search upstream 2.5.2/2.5.3 NeoForge history for reusable Stonecutter and NeoForge metadata patterns.
- [x] Confirm YACL 26.4 NeoForge Maven coordinates and APIs.
- [x] Confirm NeoForge 26.4 resource reload, config screen, key mapping, event, network, and packet APIs.
- [x] Confirm Parchment mapping availability for 26.4.
- [ ] Confirm the Nucleus Co-op release and launch/config behavior used by the developer.
- [x] No upstream or fork code was reused; no additional license/branch/commit record is needed.

### 10. Validation and Release

- [x] Exclude `GLXMixin`, `KeyboardHandlerMixin`, and `MouseHandlerMixin` from the 26.4 config while preserving valid JSON and legacy target behavior.
- [x] Track Minecraft version and excluded Mixin entries as `processResources` inputs so cached builds cannot retain stale 26.4 Mixin config.
- [x] Exclude `DemoIntroScreenMixin` from 26.4 because its version-gated class is an unannotated stub.
- [x] Rebuild and verify the packaged Mixin config and all configured Mixin classes.
- [x] Update the 26.4 water-splash rumble Mixin to target `Entity` with a valid Mixin hierarchy while preserving local-player-only rumble.
- [x] Update the 26.4 pick-block Mixin to target `Minecraft.pickBlockOrEntity()`.
- [x] Rebuild the 26.4 jar and verify all configured Mixin classes are present and annotated.
- [x] Retry client startup after applying the latest 26.4 Mixin fixes; startup reached the main menu, where a command-tree serialization error was found and fixed separately.
- [x] Retry menu clicks after fixing command argument serialization; clicks reached single-player world creation preparation.
- [x] Retry single-player world creation after fixing the `TabNavigationBar` Mixin target; the client entered the new world before the sign-editor Mixin failure.
- [x] Retry world login after the latest sign-editor/render-target fixes; the latest multi-instance test reached functional gameplay.
- [ ] Verify sign UI after the latest sign-editor/render-target fixes.
- [x] Compile the active `26.4-neoforge` target.
- [x] Package the NeoForge 26.4 JAR.
- [x] Verify Java 25 runtime compatibility through live 26.4 gameplay.
- [x] Verify startup with no controllers.
- [x] Verify startup with one controller.
- [x] Verify startup with two controller instances operating independently.
- [ ] Verify USB/Bluetooth detection and reconnect.
- [x] Verify SDL controller input; GLFW fallback is not applicable to the active 26.4 target.
- [ ] Verify controller carousel and profile selection.
- [ ] Verify key bindings, movement, look, virtual mouse, and screen navigation.
- [ ] Verify rumble, haptic, gyro, and Steam Deck behavior where hardware is available.
- [ ] Verify YACL settings load/save behavior.
- [ ] Verify the exact Nucleus Co-op launcher/config path with multiple simultaneous NeoForge instances.
- [ ] Verify profile persistence across restart and reconnect.
- [ ] Verify native libraries and hashes are packaged for supported OS/architecture targets.
- [x] Run a clean Gradle build for `26.4-neoforge`.
- [x] Confirm the JAR is collectable and publishable.

### 11. Cross-check 26.4 Rendering Against Main

- [x] Compare main-branch 26.4 rendering/Mixin patterns against the exact NeoForge 26.4.1.5-beta runtime methods, accounting for patch/version differences.
- [x] Record that main's 26.4 target is NeoForge 26.4.0.9-beta while the tested runtime is 26.4.1.5-beta; validate method names before copying its injection targets.
- [x] Correct sign-editor hooks using methods actually declared by the tested runtime, not the older main-branch `extractRenderState`/`renderSignBackground` targets.
- [x] Audit active 26.4 rendering Mixin targets and verify their methods/descriptors against runtime bytecode.
- [x] Rebuild and verify the corrected sign Mixin targets before requesting another gameplay retry.
- [x] Rebuild the 26.4 NeoForge JAR after the controller focus and virtual-mouse coordinate fixes.
- [x] Rebuild the 26.4 NeoForge JAR after the screen-transition focus and cursor-visibility fixes.
