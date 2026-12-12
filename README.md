# FRG JILI Gaming — Android starter

This is a native Android **catalogue prototype**, not a production real-money gambling app.

## Included
- FRG JILI Gaming branded dark/gold UI
- Provider navigation
- 15 SPRIBE game titles from the API response supplied in chat
- JILIGAMING marked as the primary provider; provider-specific game attribution still needs confirmation
- 24 additional slot titles from the latest supplied response, displayed in a separate unverified-provider catalogue
- No API key, wallet, deposits, withdrawals, or real-money wagering code

## Build an APK
Open this folder in Android Studio with Android SDK Platform 35 installed, allow Gradle sync, then choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

The resulting debug APK is normally at `app/build/outputs/apk/debug/app-debug.apk`.

## API integration still required
The supplied JSON confirms provider names, a SPRIBE game list, a 24-title slot list without a provider field, and one sample launch response. It does not yet provide the full endpoint paths, request parameter schemas, authentication flow, or a backend contract. Implement a server-side service that:
1. Holds RapidAPI credentials as server secrets (never in the APK).
2. Fetches providers and games.
3. Requests a fresh launch URL on demand.
4. Returns the launch URL to the Android client over HTTPS.
5. Applies provider terms, age/eligibility controls, and applicable legal requirements.

Do not expose launch tokens in logs, analytics, screenshots, or public links. The sample launch response expires in 60 seconds.

Before enabling any real-money functionality, obtain qualified legal review and confirm that the operator, game providers, and distribution channel are authorized in each target jurisdiction. This prototype intentionally contains no real-money features.
