# FoodDash — Android Food Delivery App

A fully-featured food delivery Android application built with Jetpack Compose, following clean architecture principles. Users can browse food items by category or search, add them to cart, checkout with a single tap, and track their order in real time.

---

## Table of Contents

- [Screenshots](#screenshots)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Build Variants](#build-variants)
- [Running Tests](#running-tests)
- [Demo Credentials](#demo-credentials)
- [Key Design Decisions](#key-design-decisions)
- [Dependencies](#dependencies)

---

## Features

- **Authentication** — Login, multi-step registration, forgot password, email verification
- **Onboarding** — First-launch animated tutorial (3-page HorizontalPager with Lottie)
- **Home & Discovery** — Hero banner, category carousel, auto-advancing promotions, featured and trending items
- **Search & Browse** — Debounced full-text search, multi-criteria filtering, infinite scroll pagination, category screens
- **Food Item Detail** — Customization options, add-ons, special instructions, dynamic price calculation
- **Cart** — Full cart management, coupon codes, driver tip selector, live price breakdown
- **Checkout** — Address selection, delivery scheduling, single "Pay Now" CTA
- **Order Tracking** — 6-stage status timeline, simulated driver map, ETA countdown, driver info card
- **Order History** — Filterable list, full order details, one-tap reorder
- **Profile & Settings** — Avatar picker, theme toggle (Light / Dark / System), language preference, notification toggles
- **Addresses** — Full CRUD with default address, label types (Home / Work / Other)
- **Favorites** — Toggle from any screen, animated heart, dedicated favorites grid
- **Reviews & Ratings** — 5-step post-order review flow with food quality tags and photo upload
- **Notifications** — Typed notification center with badge, swipe-to-dismiss, mark all as read
- **Promotions & Coupons** — Active deals listing, coupon wallet, clipboard copy
- **Loyalty & Rewards** — Points balance, 4-tier system (Bronze → Platinum), redeemable rewards
- **Help & Support** — Searchable FAQ accordion, contact options, issue report form, static pages
- **Dark Mode** — Full light/dark/system theme support with real-time switching

---

## Tech Stack

| Category | Library / Tool |
|----------|---------------|
| Language | Kotlin 2.0.21 |
| UI | Jetpack Compose + Material 3 |
| Build System | Gradle 8.x with Version Catalog (`libs.versions.toml`) |
| DI | Hilt 2.56.2 |
| Navigation | Compose Navigation 2.8.4 (type-safe, `@Serializable` routes) |
| Image Loading | Coil 2.7.0 |
| Animations | Lottie Compose 6.5.2 + Compose Animation APIs |
| Persistence | Jetpack DataStore (Preferences) |
| Async | Kotlin Coroutines + Flow |
| Serialization | kotlinx.serialization 1.7.3 |
| Testing | JUnit 4, MockK, Turbine, Compose UI Test |

---

## Architecture

The app follows **Clean Architecture** with an **MVI/MVVM** pattern:

```
┌─────────────────────────────────────┐
│           UI Layer                  │
│  Screen → ViewModel → UiState       │
│  Events   ↓           StateFlow     │
└─────────────┬───────────────────────┘
              │
┌─────────────▼───────────────────────┐
│          Domain Layer               │
│  Data Classes · Repository Contracts│
└─────────────┬───────────────────────┘
              │
┌─────────────▼───────────────────────┐
│           Data Layer                │
│  Repositories · Dummy Data · DS     │
└─────────────────────────────────────┘
```

- **Single Activity** — One `MainActivity`, every screen is a Compose destination
- **ViewModels** expose `StateFlow<UiState>` and receive typed `Event` sealed classes
- **Hilt modules** wire all dependencies; repositories are singletons
- **DataStore** persists cart state, auth token, theme preference, and onboarding flag

---

## Project Structure

```
app/src/main/java/com/example/fooddeliveryapp/
├── di/                         # Hilt modules
├── navigation/                 # Routes, NavGraph, AuthNavGraph, MainNavGraph
├── data/
│   ├── model/                  # Domain data classes
│   ├── local/                  # Dummy data (FoodItemData, OrderData, etc.)
│   └── repository/             # Repository implementations
├── ui/
│   ├── theme/                  # Color, Type, Shape, Theme, Spacing
│   ├── components/
│   │   ├── shared/             # StarRating, Shimmer, EmptyState, etc.
│   │   ├── food/               # FoodItemCard, CategoryCard, ReviewCard
│   │   ├── layout/             # TopBar, BottomBar, Scaffold
│   │   ├── cart/               # CartItemRow, CartSummary, CouponInput, TipSelector
│   │   ├── checkout/           # AddressStep, ScheduleStep, ReviewStep
│   │   ├── order/              # OrderTimeline, DriverInfoCard, LiveMapView
│   │   ├── account/            # AddressCard, FavoriteCard, RewardsTier
│   │   └── search/             # SearchBar, FilterBar, FilterBottomSheet
│   └── screens/
│       ├── auth/               # Login, Register, ForgotPassword, Onboarding
│       ├── home/               # HomeScreen + sections
│       ├── search/             # SearchScreen, CategoryScreen
│       ├── item/               # ItemDetailSheet
│       ├── cart/               # CartScreen, CheckoutScreen, OrderConfirmation
│       ├── orders/             # OrderTracking, OrderHistory, OrderDetail
│       ├── account/            # AccountHub, Profile, Settings, Addresses, etc.
│       ├── promotions/         # PromotionsScreen
│       ├── help/               # HelpCenter, FAQ, Contact, HelpArticle
│       └── static/             # About, Privacy, Terms
└── util/                       # Constants, Extensions, Validators, ApiSimulator
```

---

## Prerequisites

- **Android Studio** Ladybug (2024.2) or later
- **JDK 11** or later (JDK 17+ recommended)
- **Android SDK** with API 36 platform installed
- **Gradle** — wrapper included, no separate install needed
- Minimum device/emulator: Android 7.0 (API 24)

---

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/your-username/FoodDeliveryApp.git
cd FoodDeliveryApp
```

### 2. Open in Android Studio

Open the project from Android Studio: **File → Open → select the `FoodDeliveryApp` folder**.

Let Gradle sync complete. If prompted, accept any SDK or plugin update recommendations.

### 3. Run on a device or emulator

- Select a device/emulator target (API 24+) from the toolbar
- Click **Run** or press `Shift + F10`

Alternatively, build and install via Gradle:

```bash
./gradlew installDebug
```

> **Windows:** use `gradlew.bat` instead of `./gradlew`

---

## Build Variants

| Variant | Description |
|---------|-------------|
| `debug` | Development build with debugging enabled, no minification |
| `release` | Optimized build with R8/ProGuard minification and resource shrinking |

### Build a release APK

```bash
./gradlew assembleRelease
```

Output: `app/build/outputs/apk/release/app-release.apk`

> A signing keystore must be configured in `app/build.gradle.kts` before distributing a release build.

---

## Running Tests

### Unit tests

```bash
./gradlew test
```

Covers ViewModels, Repositories, and utility functions using JUnit 4, MockK, and Turbine.

### Instrumented (UI) tests

```bash
./gradlew connectedAndroidTest
```

Requires a connected device or running emulator. Covers composable rendering and multi-screen flows using Compose UI Test.

### All tests with coverage report

```bash
./gradlew test jacocoTestReport
```

---

## Demo Credentials

The app runs entirely on local dummy data — no backend required.

| Field | Value |
|-------|-------|
| Email | `demo@fooddash.com` |
| Password | `Password123!` |

Any email ending in `@test.com` with password `Test1234!` also works for additional test accounts.

---

## Key Design Decisions

**No backend / 100% offline** — All data is generated locally in `data/local/`. The `ApiSimulator` introduces realistic async delays (50–300ms) to simulate network behaviour without requiring a server.

**Pay Now only** — Checkout uses a single "Pay Now" button. There are no card forms, no payment method management, and no third-party payment SDK. This keeps the flow fast and reduces friction.

**Direct food item browsing** — There are no restaurant detail pages. Users browse and order food items directly, similar to Amazon/Blinkit. The food item is the primary entity.

**Theme stored in DataStore** — The selected theme (Light / Dark / System) is persisted across restarts. Changing the theme takes effect immediately without restarting the app.

**Cart survives process death** — Cart state is written to DataStore on every change and restored on app launch, so users never lose their cart.

---

## Dependencies

All dependency versions are declared in `gradle/libs.versions.toml`.

| Dependency | Version | Purpose |
|------------|---------|---------|
| `hilt-android` | 2.56.2 | Dependency injection |
| `navigation-compose` | 2.8.4 | Type-safe screen navigation |
| `coil-compose` | 2.7.0 | Async image loading with crossfade |
| `lottie-compose` | 6.5.2 | JSON-based animations |
| `kotlinx-serialization-json` | 1.7.3 | Type-safe JSON / route args |
| `datastore-preferences` | 1.1.1 | Async key-value persistence |
| `material-icons-extended` | BOM | Expanded Material icon set |
| `lifecycle-viewmodel-compose` | 2.10.0 | ViewModel integration |
| `mockk` | 1.13.13 | Unit test mocking |
| `turbine` | 1.2.0 | Flow / StateFlow testing |
| `coroutines-test` | 1.9.0 | Coroutine test utilities |

---

## License

This project is Testing purpose.
