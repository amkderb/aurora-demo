# Aurora (demo)

A tiny offline UI demo of the Aurora browser for Ace: pure Kotlin + Jetpack Compose, no browser engine (no GeckoView, no WebView), no network permission. Every button is a mock that shows a toast.

- Package: com.ace.aurora
- Version: 1.0 (versionCode 1)
- Screens: Aurora home (masthead, hero card, shortcuts, pills, stats), YouTube page (player card, title, chips, glowing "Video found · 3:22 · 720p — Download with Sonar" chip), More bottom sheet (13 tiles incl. Detect videos, Block ads ON) and the Detect videos sheet (3 found items with duration/quality/size, 'Download with Sonar?'), address bar with lock and Ask Pally badge, bottom nav (back, forward, home, tabs badge 7, downloads, more), Home/YouTube tabs
- Look: ink #070B12, emerald #3DDC84, gold #F4C95D, bold serif type
- Build: GitHub Actions (Build APK), Gradle 8.9, AGP 8.7.3, Kotlin 1.9.24, Compose BOM 2024.09.03
- The APK lands on the release "latest" as aurora.apk and aurora-<short sha>.apk
- Never set up for Google Play.

This is a UI mock only. It does not load any website. The real browser (GeckoView engine, tabs, downloads, Ask Pally, video sniffer, real Detect videos scan) comes later.
