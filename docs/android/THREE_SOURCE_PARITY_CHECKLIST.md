# Three-source parity checklist

## Stable 9.3.2 synchronization ledger (2026-12-15)

This scheduled sync completed host-side verification and publication. Device
runtime validation was not performed because this sync prohibits device access.

| Stage | Status | Acceptance |
|---|---|---|
| Integrate exact official stable source | COMPLETE | Merged official `9.3.2` (`682e2695c1e6d52cec35a6ff558f5361957fdaec`) into the existing published branch without rewriting its ancestry; audited every upstream-changed path and preserved the Android and dual-screen behavior. Updated provenance, parity references, and numeric release identity `9.3.2.1`. |
| Integrated host verification | COMPLETE | Pester source-contract suite 73/73; Gradle `testReleaseUnitTest` 25/25; `assembleRelease` succeeded; generated 9.3.2 `soh.o2r` validated and included; signed APK passed worker Normalize/Verify and independent package/version/ABI/payload/ZIP+ELF alignment checks. Physical-display runtime remains unverified because this sync forbids device access. |
| Public delivery | COMPLETE | Verified source commit `262fc5e8296149affd0d25e53998890b795207fa` is on the existing public `main`; normal release `9.3.2.1` has exactly one APK and its SHA-256 sidecar. Authenticated download, checksum, signing-policy Verify, independent APK verifier, and release API/APK-asset discovery all passed. |

Current source-stage reconciliation: upstream tag and exact commit are
revalidated; the existing public `main` was at local published tip
`950020b0360b5d6e0a8a9fe1e3f1e7f7cd9dd04c`. All 46 official changed files are
present; the 40 paths without a maintained Android delta match `9.3.2`
byte-for-byte. The six overlapping paths were reviewed as scoped Android or
dual-screen changes. The only merge conflict was `CMakeLists.txt`; the result
uses upstream project version 9.3.2 and preserves Android job pools, the
libultraship compatibility patch, tools-only asset build, and Windows compiler
limits. The upstream libultraship gitlink is unchanged. The version manifest
resolves to `9.3.2.1` / `903002001`, greater than `9.3.1.1` / `903001001`.
Host verification completed: the source-contract suite passed 73/73; Gradle
`testReleaseUnitTest` passed 25/25 and `assembleRelease` produced the expected
arm64-v8a APK. Native preparation generated `soh.o2r` from the exact 9.3.2
source graph (SHA-256
`a534ce9f3dade1314baea9959c6471e18c8ed3ef45b48bd56ebc19fe0eec6f5d`); the
asset validator passed and that archive is included in the APK. The Pipeline
ticket for native preparation was stopped after the script returned `Prepared`
and exit code 0 but left a Visual Studio `vctip.exe` telemetry child in the
process job; its final workflow result was 130 with process-tree exit verified.
This lifecycle anomaly is recorded rather than represented as a clean Pipeline
success. The Gradle ticket completed normally (exit 0; tree exit verified).
The persistent signing worker Normalize and Verify passed with the pinned
certificate. The independent APK verifier passed package, numeric version,
arm64-only ABI, 16 KiB ZIP alignment, all ELF LOAD segments 16 KiB aligned,
forbidden-payload, and SHA-256 checks. APK SHA-256 is
`d4ad77f015e9efb406683bea86d8b133fee8ffccae4ad95bf4876c27c66386d3`.
No device was accessed or used for validation.

During host-verification preflight, the Windows build module's Gradle route was
found to call a removed standalone helper. That made the existing authorized
Windows release workflow unavailable. The route now uses the installed native
Coordinator and requires the original compilation-readiness ticket/attempt;
the full Pester source-contract suite passes (71/71), as do provenance and
three-source feature-parity checks. The same suite exposed that the controller
settings updater used a file-move overload unavailable in Windows PowerShell;
its replacement now uses same-directory atomic replacement with cleanup, and
the controller-layout regression tests pass. A first bounded native build
preflight also found that Windows PowerShell treated expected `java -version`
stderr as a terminating error before the Gradle gate; the process wrapper now
captures native stderr and trusts the explicit process exit code. The regression
test and full suite pass (72/72). The first managed native-preparation attempt
successfully built and validated the 9.3.2 `soh.o2r`, but the monolithic builder
then tried to create a nested Gradle Coordinator request from inside a
Pipeline-gated child. Coordinator rejected it before Gradle dispatch because
the child had no calling-chat identity; the root chat's `gradle owner` binding
is valid. No Gradle task ran. The Pipeline ticket remained open only because
its CMake/MSBuild reusable node outlived the failed child; after confirming no
build process remained, that exact ticket was stopped and its process-tree exit
was verified. The readiness receipt was closed without claiming a build
result. The builder now has a native-preparation-only mode so the actual Gradle
tasks can be launched directly by this chat through the Coordinator Gradle
gate. The first no-Gradle execution proved that CMake's configure/compiler-probe
step also starts an MSBuild node before the build-tool argument applies; its
exact Pipeline ticket was stopped after the script emitted a valid prepared
result and only the reusable MSBuild child remained, with process-tree exit
verified. The builder now scopes MSBuild no-reuse across CMake configuration
and explicitly disables node reuse for the target build. The focused
Windows-builder contract tests passed (12/12); the final full source-contract
suite passed (73/73). Gradle release unit tests passed (25/25), the signed
`9.3.2.1` APK passed both signing and independent verification, and the public
release was downloaded and reverified. Release:
https://github.com/Darkaxt/Shipwright-Android-Dual-Screen-Bleeding-Edge/releases/tag/9.3.2.1.

This is the completion ledger for the Android dual-screen port. A checked item has a concrete implementation and host-side evidence. An unchecked item is either a confirmed gap or still lacks evidence strong enough to claim parity.

Source pins:

- HarbourMasters/Shipwright `9.3.2`: `682e2695c1e6d52cec35a6ff558f5361957fdaec`
- Waterdish/Shipwright-Android `main`: `c9d8f4a1219d4db0b577a050634679f72f7b3595`
- chilhaps/Shipwright-Android-Dual-Screen `main`: `33185ad59e011959aa6a6fbcf4a854f123b7e4a3`

## Level 1: HarbourMasters/Shipwright 9.3.2

- [x] The exact official stable commit is an ancestor of the maintained branch.
- [x] Official 9.3.2 gameplay, randomizer, renderer, assets, menus, network features, and desktop behavior remain the base rather than the older Android forks' 9.0.2 snapshot.
- [x] Every non-Android divergence imported from the modern Android reference is classified; `excluded-divergence` paths are byte-equivalent to official 9.3.2.
- [x] Android-compatible OTRExporter, ZAPDTR, and libultraship commits are pinned and recorded without replacing the official game tree with development/nightly Shipwright code.
- [x] The generated `soh.o2r` belongs to the official 9.3.2 source graph and the APK contains no ROM, OTR, save, state, or quest payload.

Evidence: `verify-overlay.ps1`, `verify-provenance.ps1`, `PROVENANCE.md`, and the stable-ancestor gate in `verify-feature-parity.ps1`.

## Level 2: Waterdish/Shipwright-Android

### Application and storage

- [x] Android application project, SDL activity, OpenGL ES build, Android 7+ minimum SDK, and landscape activity behavior.
- [x] First-run setup blocks native startup until required files exist.
- [x] Shared `/SOH` storage, migration from app-private storage, save preservation, and a persistent `mods` folder.
- [x] Missing or version-stale packaged assets are recopied without deleting user saves or mods.
- [x] System document picker and in-app OTR extraction flow.
- [x] Every ROM hash supported by the maintained official extractor is packaged as canonical metadata.
- [x] Raw `.z64` selection remains supported; `.zip` and `.7z` selections extend it by hash-validating extracted candidates.
- [x] Archive import iterates all `.z64` entries and accepts exactly one supported hash without relying on compressed size.

### Input and mobile behavior

- [x] Complete Waterdish touch overlay and visibility/eye-button preference.
- [x] Preserve Waterdish C-button gameplay semantics while retaining the newer direct menu-navigation injection. The directional touch cluster now emits Waterdish's right-stick C-button axes and independently injects direct menu-navigation keys.
- [x] Left analog stick, A/B/X/Y, L/R/Z, Start, and overlay hide/show behavior.
- [x] Controller Back/Select opens the Enhancements menu, including after activity transitions.
- [x] Ignore Android pseudo-gamepads such as fingerprint sensors while retaining the touch virtual controller. Known `uinput-*` sensor names are rejected at SDL's Android input-device boundary before native joystick registration.
- [x] Controller add/remove/reconnect refresh behavior is retained by the modern libultraship implementation.
- [x] Device gyroscope support is carried by the Android-compatible libultraship layer and declared optional in the manifest.
- [x] Touch free-look camera input and its in-game setting.
- [x] First-person touch action pulse/hold behavior.
- [x] Controller/device rumble with handset fallback and bounded vibration duration.
- [x] Keep-screen-awake behavior.
- [x] Android GUI scaling and controller-mapping window usability are retained through the modern libultraship Android scaling path.
- [x] Waterdish Android collision-rounding/pushblock behavior is retained where still required on the 9.3.2 base.
- [x] Waterdish's Android near-plane/depth workaround is retained in the current Prism GLES vertex shader, with CPU near clipping still disabled.
- [x] `gamecontrollerdb.txt` is packaged.

### Build and delivery

- [x] Four-ABI debug build and arm64-v8a release build, matching the final Waterdish build-type contract.
- [x] Reproducible Windows-native build entry point performs an isolated non-linked checkout under `D:\Temp`, builds `GenerateSohOtr`, validates `soh.o2r`, runs Android unit tests, and assembles the arm64 release APK without Docker.
- [x] CI uses the same Windows-native entry point, checks out submodules, builds `soh.o2r`, runs Android unit tests, assembles an unsigned release candidate, and uploads it as an artifact.
- [x] Release signing is external to Gradle and uses the persistent per-package identity.

Evidence: Android unit tests, `verify-feature-parity.ps1`, `verify-apk.ps1`, signing-worker verification, and the source paths cited in `FEATURE_PARITY.md`.

## Level 3: chilhaps/Shipwright-Android-Dual-Screen

- [x] Presentation-capable non-default display discovery.
- [x] Display add/remove/change listener and idempotent start/stop lifecycle.
- [x] Secondary `Presentation` with a native `SurfaceView` and JNI surface lifecycle.
- [x] Secondary EGL surface/context sharing the primary renderer's HUD framebuffer texture.
- [x] Dedicated 320x240 HUD framebuffer and 4:3 aspect correction.
- [x] HUD framebuffer is cleared at the start of a HUD frame to prevent stale elements.
- [x] Core gameplay HUD redirection leaves the 3D world and menus on the primary display.
- [x] Keep Z-target reticle and enemy health bar on the primary display without clearing already-rendered secondary HUD elements. The HUD pass now pauses and resumes its framebuffer target without starting a second clearing pass.
- [x] Present the completed HUD once per rendered frame and restore primary EGL bindings.
- [x] Secondary surface is destroyed on pause, display removal, and activity destruction.
- [x] `Dual-Screen HUD` setting is present under Graphics/UI and defaults on when an eligible display exists.
- [x] A failed or missing secondary surface falls back to normal single-screen HUD rendering.

### Thor composition

- [x] Primary display hosts gameplay and menus.
- [x] Secondary display layers the native HUD surface below the complete touch-controller overlay.
- [x] Removing/dismissing the secondary presentation reparents the same overlay to the primary display.
- [x] The eye button hides only touch controls; it does not disable the secondary HUD.
- [x] Both display windows restore immersive fullscreen after creation, resume/start, and focus changes.
- [ ] Physical two-display behavior remains unclaimed until separately authorized runtime validation; host completion must not use ADB as a substitute.

Evidence: Java lifecycle tests, native routing tests, controller-overlay routing tests, `immersive-fullscreen.Tests.ps1`, `waterdish-mobile-parity.Tests.ps1`, and `verify-feature-parity.ps1`.

## APK release identity

- [x] `Android/version.properties` is the single version source.
- [x] Numeric updater-safe `versionName=9.3.2.1`.
- [x] Monotonic `versionCode=903002001`, greater than all prior released APK codes.
- [x] Numeric release tag `9.3.2.1` matches `versionName` and the APK filename; descriptive wording is confined to the release title.
- [x] Gradle output naming, manifest metadata, APK verifier expectations, and release tag derive from the same manifest.
- [x] Rebuild after all host-side parity gaps close and verify the final signed APK against package, version, ABI, alignment, signer, and forbidden-payload gates.
- [x] Publish exactly the verified signed `9.3.2.1` artifact and checksum.
- [x] Verify the published GitHub release metadata and downloadable APK expose the `9.3.2.1` version identity to updater clients.

## Completion rule

Three-level parity is complete only when every item above is checked, all host tests and the full release build pass, the signed APK passes package/version/ABI/alignment/signer/payload checks, and the public release asset is independently downloaded and reverified. Device operations are outside this checklist unless explicitly authorized.
