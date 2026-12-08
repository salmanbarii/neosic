# Neosic Releases

This document tracks all available releases for Neosic. 

## [v1.4.13] - 2026-12-08 (Latest)
[Download on GitHub](https://github.com/salmanbarii/neosic/releases/tag/v1.4.13)

**Performance — ship the optimized (non-debuggable) build**
- The distributed APK is now built from the `release` variant, which is non-debuggable.
  Compose debug instrumentation made the old builds several times slower: on the emulator,
  the same fast-scroll benchmark was ~4x worse on the debug build (50th-percentile frame time
  550 ms vs 150 ms; 90th 1900 ms vs 450 ms).
- R8 remains off (it OOMs on low-RAM build machines); `isDebuggable = false` alone recovers the
  bulk of the scrolling performance.
- The optimized build keeps the same package as before, so it installs over an existing Neosic
  install without uninstalling.

## [v1.4.12] - 2026-12-08
[Download on GitHub](https://github.com/salmanbarii/neosic/releases/tag/v1.4.12)

**Performance — fast-scroll jank fix**
- Restored the Compose stability configuration (`compose_stability_config.conf`) that the upstream
  merge had dropped. It marks the immutable `:innertube` item models (`YTItem`, `SongItem`,
  `AlbumItem`, `PlaylistItem`, `ArtistItem`, `Artist`, `Album`) as stable so Compose can skip
  unchanged list rows during scrolling instead of recomposing them. This is the main fix for the
  laggy fast-scroll on Home, Search, Library, Album and Artist screens.
- Restored `distinctUntilChanged()` on `DownloadUtil.getDownload()` so unrelated download-progress
  ticks no longer invalidate every visible list item.

## [v1.4.11] - 2026-12-08
[Download on GitHub](https://github.com/salmanbarii/neosic/releases/tag/v1.4.11)

Merged the latest upstream Echo Music codebase (v1.4.11, 718 commits ahead of the previous
v1.2.3.1 base) into Neosic, keeping all Neosic branding — app name, `com.neosic.music`
application id, icons, colours and user-facing strings.

**New features (from upstream)**
- Local Taste Engine: offline, account-free recommendations with taste-mix generation.
- Music Flow: full-screen vertical swipe discovery with like/playlist/share/lyrics actions.
- Android Auto improvements: browsable Home shelves, artwork, and reliable playback resumption.
- Spotify import/session reliability fixes, plus "Echo Connect" LAN sync, Music DNA,
  lossless/hi-res pipelines, USB DAC support and a Material 3 Expressive redesign.

**Build**
- Added upstream modules `:usbaudio`, `:metadata`, `:dsp-core`, `:audio-dsp` and `:domain`.
- Startup OTA update checks remain disabled by design (updates are manual).

## [v1.2.4] - 2026-12-07
[Download on GitHub](https://github.com/salmanbarii/neosic/releases/tag/v1.2.4)

**Performance & Stability**
- Fixed UI lag, sluggishness, and stutter when scrolling fast through list-heavy screens
  (Home, Library, Search, Album, Artist, and Playlist) — sorting/filtering is now memoized,
  list models are marked stable for Compose skipping, and redundant per-item work was removed.
- Fixed an "app not responding" (ANR) followed by a crash that could occur during long
  playback sessions (roughly 30–60 minutes). Queue/player-state persistence no longer does
  blocking disk writes on the main thread, leaked per-session background jobs are now
  cancelled when the player service is torn down, and released crossfade/equalizer audio
  processors are no longer retained.
- Reduced playback-time overhead: widget refreshes were changed from 5×/second to once per
  second with cached bitmaps, and preference reads no longer block the main thread mid-crossfade.

## [v1.2.2] - 2026-08-28
[Download on GitHub](https://github.com/salmanbarii/neosic/releases/tag/v1.2.2)

**Bug Fixes**
- Fixed a crash that occurred when adding a song to a playlist, album, or artist before it was fully loaded.
- Fixed a crash caused by outdated saved settings after an app update; the app now falls back to a safe default instead of crashing.
- Fixed Spotify login issues where signing in with Google, Apple, or Facebook could show a black screen or fail to complete.
- Fixed the "Update Available" dialog not matching the app's overall theme and styling.

**Design Improvements**
- Updated input fields and dialog buttons (including in Spotify Import) to use a more rounded, modern look consistent with Material You design.

**Other Changes**
- Updated select app components to their latest stable versions for improved reliability.

## [v1.2.1] - 2026-08-28
[Download on GitHub](https://github.com/salmanbarii/neosic/releases/tag/v1.2.1)

I am pleased to announce the initial release of the updated Neosic repository.

Recently, the project was subjected to a legal takedown notice. Since then, I have taken all necessary actions and made the required adjustments to the codebase and documentation to ensure full legal compliance. 

With these changes complete, I am excited to restore access to the project. I would like to extend my deepest gratitude to all of you for your unwavering support and patience during this period. Thank you for standing by me.

---

## 📋 Pull Request & Release Note Guidelines

**ATTENTION CONTRIBUTORS:** To maintain a clean and standardized changelog, all community contributions added to this file MUST strictly follow this format:

`- \`<type>(<scope>): <summary>\` ([#PR_NUMBER](URL)) by @username`

- **PR Titles** must follow [Conventional Commits](https://www.conventionalcommits.org/).
- **Descriptions** must be clear, concise, and professional.
- PRs that do not follow this strict formatting will **not** be merged.
