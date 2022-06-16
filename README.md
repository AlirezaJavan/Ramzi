# رمزیاب (RamzYab)

An Android app that automatically detects OTP (one-time password) codes from incoming SMS messages and copies them to the clipboard — no manual interaction required.

Built for the Iranian market and distributed via [CafeBazaar](https://cafebazaar.ir/app/com.javan.ramzi).

---

## Features

- **Automatic OTP detection** — listens for incoming SMS in the background and extracts numeric codes based on Persian OTP keywords (رمز, رمز پویا, رمز دوم)
- **Instant clipboard copy** — detected code is copied to the clipboard immediately
- **Heads-up notification** — a high-priority notification displays the code with a "Copy Again" action button
- **Toast feedback** — brief on-screen toast confirms the copied code
- **OTP history** — last 50 detected codes are stored locally (Room) with sender number and timestamp
- **Home screen widget** — shows service status and the last detected code; tapping opens the app
- **Quick Settings tile** — toggle the service from the notification shade without opening the app
- **Battery optimization exemption** — prompts the user to whitelist the app so the OS doesn't kill the background service
- **Boot persistence** — service restarts automatically after device reboot
- **WorkManager keepalive** — periodic 15-minute work request reschedules the service if the OS kills it

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose (RTL / Persian) |
| DI | Hilt |
| Background | Foreground Service + WorkManager |
| Local storage | Room |
| Architecture | Multi-module, MVVM + clean layers |
| Crash reporting | ACRA (email) |
| Min SDK | 23 (Android 6) |
| Target SDK | 37 |

---

## Module Structure

```
RamzYab/
├── app/                        # Application shell, services, widget, tile
│   ├── services/SmsService     # Foreground service — registers SMS receiver
│   ├── widget/RamziWidget      # AppWidget provider
│   ├── tile/SmsQsTile          # Quick Settings tile (API 24+)
│   ├── receivers/CopyAgainReceiver
│   └── broadcasts/Startup      # BOOT_COMPLETED receiver
│
├── core/
│   ├── common/                 # Shared utilities, coroutine dispatchers
│   ├── data/                   # Repositories, Room database (OTP history), Clipboard
│   ├── domain/                 # Use cases (ExtractCodeFromSmsUseCase)
│   └── notifications/          # NotificationHelper, SmsServiceManager, WorkManager worker
│
├── feature/
│   └── home/                   # HomeScreen (service toggle + permissions), HistoryScreen
│
└── build-logic/                # Convention plugins (AGP 9.x)
```

---

## Permissions

| Permission | Purpose |
|---|---|
| `RECEIVE_SMS` | Read incoming SMS messages |
| `RECEIVE_BOOT_COMPLETED` | Restart service on boot |
| `FOREGROUND_SERVICE` | Run persistent foreground service |
| `FOREGROUND_SERVICE_SPECIAL_USE` | Foreground service type (API 34+) |
| `POST_NOTIFICATIONS` | Show OTP notification (API 33+) |
| `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` | Prevent OS from killing the service |

---

## Build

```bash
./gradlew assembleDebug
./gradlew assembleRelease
```

Release builds use R8 minification and resource shrinking (`isMinifyEnabled = true`, `isShrinkResources = true`).

---

## Architecture Notes

- **Convention plugins** in `build-logic/` centralise AGP, Kotlin, Compose, and Hilt configuration across modules.
- **`SmsService`** uses `FOREGROUND_SERVICE_TYPE_SPECIAL_USE` on API 34+ (Android 14+) and falls back to type `0` on older versions where types are optional. `DATA_SYNC` is intentionally avoided since it is forbidden for apps targeting API 35+.
- **Hilt `@EntryPoint`** is used inside `SyncServiceWorker` to avoid requiring a custom `WorkerFactory`.
- **SMS broadcast receiver** is registered dynamically with `RECEIVER_EXPORTED` since `android.provider.Telephony.SMS_RECEIVED` is sent by the telephony stack (`android.uid.phone`), not `android.uid.system`.
