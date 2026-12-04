# ZEROPING Android

A native Android starter app with a black/neon-green interface, TCP reachability checks, manual proxy/VPN URI storage for the current app session, and QR import via Google Code Scanner.

## Important limitations
- This build does **not** include a VPN tunnel engine or server infrastructure. No VPN connection is advertised or activated.
- The server list contains public DNS resolver IPs used only for a TCP port-443 reachability timing test. These are not VPN servers and the timing is not ICMP ping or VPN latency.
- Configs are currently kept in memory for the current app session and are not connected to a tunnel engine.
- QR scanning requires Google Play services.

## Build APK
Push this project to a GitHub repository. GitHub Actions runs `.github/workflows/build-apk.yml` on push or manually from Actions. Download `ZEROPING-debug-apk` from the workflow run's Artifacts section. This is a debug APK, not Play Store signed.
