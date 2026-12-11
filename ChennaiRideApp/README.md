# Chennai Ride App — Core Java 17

A console-based Chennai ride-hailing domain project. It uses only the JDK and is designed for VS Code on Windows/Linux.

## Run

- Install JDK 17 or later.
- Windows: open this folder in VS Code and run `build.bat`.
- Linux/macOS: run `chmod +x build.sh && ./build.sh`.
- Both scripts compile with `javac --release 17`, execute the console application and write `output.txt`.

## Package map

- `app`: deterministic console demonstration and seeded Chennai sample data.
- `model/common`: immutable `Money` (BigDecimal), `Location` (Haversine distance), Chennai place constants.
- `model/user`: abstract `User`, `Customer` wallet/outstanding fees/coupons, `Captain` KYC/availability/vehicle/dues.
- `model/vehicle`: abstract `Vehicle`, Bike/Auto/Cab hierarchy and vehicle-specific fare rates.
- `model/ride`: `Ride` aggregate with guarded lifecycle transitions, OTP, one-time destination change, end-early, immutable timeline, fare receipt and enums.
- `model/payment`: `Payable` interface and Cash/UPI/Wallet implementations.
- `notification`: `Notifier` abstraction and Push/SMS implementations.
- `service`: fare, matching, payment, ride orchestration, earnings ledger and ratings.
- `exception`: checked `RideHailingException` hierarchy for ride/business errors.
- `time`: deterministic `SimulatedClock`.
- `check`: lightweight automated self-check runner.

## OOP concepts demonstrated

| Concept | Example |
|---|---|
| Encapsulation | private state in `Ride`, `Customer`, `Captain`; no public ride status setter |
| Abstraction | abstract `User` and `Vehicle`; `Payable` and `Notifier` interfaces |
| Inheritance | `User -> Customer/Captain`; `Vehicle -> Bike/Auto/Cab -> CabEconomy/CabPremium` |
| Runtime polymorphism | vehicle fare/rate overrides; `Payable.pay()` dispatch |
| Overloading | constructors and `Money.of(...)` overloads |
| Composition | `Captain` owns a final `Vehicle` reference |
| Aggregation | `Ride` refers to `Customer` and assigned `Captain` |
| Immutability/value equality | `Money`, `Location`, `FareReceipt`; unmodifiable ride timeline |
| Enums | vehicle type, ride status, payment method/status, ride event and cancellation reason |
| Static/final | ID counters, platform percentage constants, final value/model classes and fare method |
| Checked exceptions | `RideHailingException` subclasses for invalid transitions/booking failures |

## Implemented behavior

- Java 17/JDK-only build; BigDecimal-backed rupee values; TN registration validation; Chennai distance and vehicle fare calculations.
- Vehicle matching considers KYC/online/busy state, vehicle type, 7.5 km radius, trip preference and cash dues threshold.
- `Ride` enforces REQUESTED → CAPTAIN_ASSIGNED → CAPTAIN_ARRIVED → IN_PROGRESS → COMPLETED; OTP must verify before starting; third wrong OTP cancels; destination can change once; early end is supported; timeline is read-only.
- Fare calculation includes waiting, surge, night charge, coupon, previous fees and GST. Payment strategies are polymorphic. UPI outage and wallet failure are represented as failed attempts.
- Daily earnings ledger records captain net, platform commission, GST and cash/digital collections and exposes `isBalanced()`.
- SelfCheck exercises core value objects, fares, vehicle behavior, payment/wallet behavior, notifications and ride lifecycle.

## Assignment coverage note

This is an upgraded working foundation, not a claim that every rubric item is fully implemented. The handout's full 12-scenario simulated day still needs complete end-to-end orchestration for every branch (especially deferred fee settlement to the original captain, complete cash dues accounting/settlement, retryable PAYMENT_PENDING ride payment, and all scenario-specific output). Worked examples and self-checks should be compared against the handout before submission. Review the code and adapt it to your instructor's expectations; do not submit features as complete unless you have verified them.
