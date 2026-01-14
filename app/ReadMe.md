# Goals:
- not ui focused - more backend, security, kmm, performance, architecture focused
- ui after logic is complete

## Auth Module
make a real Auth module with OIDC and OAuth2 flows (auth code, pkce, client credentials, device code, refresh token, etc.)
- use OkHttp with Retrofit to handle auth with interceptors and authenticators
- securely store tokens with DataStore and encryption
- implement MFA with TOTP and push notifications
- implement biometric authentication with fingerprint and face recognition
- implement SSL pinning with OkHttp

### User Update Profile
make a user profile update screen 
- allow user to update name, email, password
- main purpose is to practice correct OIDC token auth for accessing protected user info endpoints
- might need to create a backend server with spring boot to handle this

---

## KMM Module
make a product listing and cart modules with KMM/CMM 
- use Ktor for networking with coroutines and serialization
- use SQLDelight for local database with encryption
- use Koin for dependency injection
- use correct navigation pattern to escape from shared module to android and ios modules
  - I have ChatGPT conversation saved on this topic [here](https://chatgpt.com/c/6953e5dc-3dfc-8326-8a78-493a79cc39b9)
- auth is not required for these modules as they are public product listings - no need for expected/actual for auth in shared module

### Image for product listing
- use cocktail api or another public api for product data
- use Coil Multiplatform for image loading and caching 
  - Coil should work with KMM because it's a kotlin library and supports multiplatform projects
  - optimize with placeholders, downsampling, and memory/disk caching
    - downsample with dispatcher.default to avoid blocking main thread
    - think of tradeoffs of memory vs disk caching
- implement pagination with Ktor and SQLDelight -> is paging 3 available for KMM/CMM yet?
- ensure keys are used for lazy lists in Compose Multiplatform
- implement search and filter functionality
- implement offline caching with SQLDelight and WorkManager for periodic syncs with Ktor

---

## Checkout Module
make a checkout module with different payment methods (credit card, paypal, and google pay)
- use Payment SDKs for each payment method
- ensure PCI compliance and security
- implement order summary and confirmation screens
- ensure back navigation works correctly back to shared and non-shared modules depending on where user came from
- removing item from cart logic - not on checkout screen but on shared cart module - ensure cart updates correctly across modules and freezes on checkout screen
  - some notes in the same ChatGPT conversation linked above

--- 

