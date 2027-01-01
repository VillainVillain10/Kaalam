# Kaalam 2027 (காலம்) — Tamil Nadu Calendar & Local Utility Super App

100% offline-first Android app (Jetpack Compose, 120Hz Liquid Glass presets, verified 2027 TN Govt G.O. 613 holidays, 1950–2050 astronomical engine, all 38 TN districts, manual + dual Work/Native location pin, IMD Red/Orange/Yellow weather alert engine, category-wise விலை நிலவரம் with exact Last Updated date/time, TNPSC 2027 & board exams, Tamil/English/Tanglish).

## GitHub Codespaces & Actions Build
1. Open this repository in **GitHub Codespaces** (or push to GitHub).
2. **GitHub Actions** (`.github/workflows/build-apk.yml`) automatically runs JUnit tests and builds `Kaalam2027-debug.apk`.
3. In Codespaces terminal:
   ```bash
   ./gradlew testDebugUnitTest
   ./gradlew assembleDebug
   ```
4. **Daily Market Price Sync:** `.github/workflows/update-tn-prices.yml` fetches `data.gov.in` mandi data and updates `app/src/main/assets/tn_prices_latest.json` with an IST timestamp.
