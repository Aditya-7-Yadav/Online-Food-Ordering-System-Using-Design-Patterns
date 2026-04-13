# dp_ta — Online Food Ordering System (Design Patterns)

## Project Idea (Recommended)
A **console-based Online Food Ordering System** that demonstrates how multiple patterns work together in a real workflow:
- Build a customizable order (items + addons)
- Place order and process payment
- Automatically notify the User and Restaurant when order status changes

This is realistic, easy to explain in viva, and shows clean integration.

---

## Patterns Used (and why)

### 1) Creational — Factory Method (Payments)
**Where:** `com.sem6.dp.foodorder.payment.*`

**Why:** Payment method selection changes by user choice (Card / UPI / Cash). Factory Method keeps object creation centralized and extensible.

**How it helps:**
- `PaymentFactory` defines the creation contract.
- Concrete factories (`CardPaymentFactory`, `UpiPaymentFactory`, `CashOnDeliveryFactory`) decide which `Payment` to instantiate.
- Adding a new payment type later requires adding a new `Payment` + `PaymentFactory` and registering it.

### 2) Structural — Decorator (Food addons)
**Where:** `com.sem6.dp.foodorder.menu.*`

**Why:** Food items often have addons (extra cheese, extra spicy, cold drink combo). Decorator allows adding features dynamically without creating many subclasses.

**How it helps:**
- `FoodItem` is the component.
- Base items (`MargheritaPizza`, `VegBurger`, `FrenchFries`) are concrete components.
- `FoodItemDecorator` wraps another `FoodItem`.
- Addons (`ExtraCheese`, `ExtraSpicy`, `AddColdDrink`) add cost + description.

### 3) Behavioral — Observer (Order status notifications)
**Where:** `com.sem6.dp.foodorder.model.Order` and `com.sem6.dp.foodorder.notification.*`

**Why:** Many parties react to order changes (User, Restaurant, delivery team, analytics). Observer makes the order publish events without tight coupling.

**How it helps:**
- `Order` is the Subject.
- `OrderObserver` is the Observer interface.
- `UserNotificationObserver` and `RestaurantNotificationObserver` are concrete observers.

---

## Integration (IMPORTANT for marks)
All three patterns are used **in one single checkout flow**:
1. The order is built using **Decorator** (custom items with addons).
2. During checkout, payment is created using **Factory Method**.
3. Every time the order status updates, **Observer** automatically notifies the User and Restaurant.

---

## Flow of Execution (Step-by-step)
1. `App` creates `User` and `Restaurant`.
2. `App` builds menu items with addons using Decorator:
   - Example: `MargheritaPizza` → `ExtraCheese` → `AddColdDrink`
3. `App` creates `Order` and adds items.
4. `App` registers observers (User + Restaurant) to the order.
5. `OrderService.checkout(...)` starts checkout:
   - Sets status to `PLACED` (observers print notifications)
   - Calls `PaymentService.payForOrder(...)`
   - If payment succeeds: status goes to `PAID → PREPARING → OUT_FOR_DELIVERY → DELIVERED`
   - Each status change triggers Observer notifications

---

## How to Run (No libraries required)

### Windows PowerShell
From the `dp_ta` folder:

```powershell
# compile
$files = Get-ChildItem -Recurse -Filter *.java -Path src | ForEach-Object { $_.FullName }
javac -d out $files

# run
java -cp out com.sem6.dp.foodorder.App
```

### Linux/macOS (bash)
```bash
javac -d out $(find src -name "*.java")
java -cp out com.sem6.dp.foodorder.App
```

---

## Sample Output
(Your output will be very similar.)

```

=== CHECKOUT START ===
[Order] Order{id='ORD-1001', user='Aarav Sharma', restaurant='Spice Hub', total=INR 527.00}
   1. Margherita Pizza + Extra Cheese + Cold Drink  (INR 269.00)
   2. Veg Burger + Extra Spicy  (INR 139.00)
   3. French Fries + Extra Cheese  (INR 119.00)
[Order] Total: INR 527.00
[Notification -> USER] Aarav Sharma | order=ORD-1001 | CREATED -> PLACED
[Notification -> RESTAURANT] Spice Hub | order=ORD-1001 | CREATED -> PLACED
[Payment] method=UPI(aarav@upi) | order=ORD-1001 | amount=INR 527.00
[Payment] SUCCESS: UPI collect approved | upiId=aarav@upi | order=ORD-1001
[Notification -> USER] Aarav Sharma | order=ORD-1001 | PLACED -> PAID
[Notification -> RESTAURANT] Spice Hub | order=ORD-1001 | PLACED -> PAID
[Notification -> USER] Aarav Sharma | order=ORD-1001 | PAID -> PREPARING
[Notification -> RESTAURANT] Spice Hub | order=ORD-1001 | PAID -> PREPARING
[Notification -> USER] Aarav Sharma | order=ORD-1001 | PREPARING -> OUT_FOR_DELIVERY
[Notification -> RESTAURANT] Spice Hub | order=ORD-1001 | PREPARING -> OUT_FOR_DELIVERY
[Notification -> USER] Aarav Sharma | order=ORD-1001 | OUT_FOR_DELIVERY -> DELIVERED
[Notification -> RESTAURANT] Spice Hub | order=ORD-1001 | OUT_FOR_DELIVERY -> DELIVERED
=== CHECKOUT END ===

Demo finished.
```

---

## Extensibility (Bonus)
- Add a new addon: create a new decorator class extending `FoodItemDecorator`.
- Add a new payment method: implement `Payment`, create a new `PaymentFactory`, register it in `PaymentFactoryRegistry`.
- Add a new notification receiver: implement `OrderObserver` and register it with the order.

### Quick viva demos
- Switch payment type in `App` by changing the line:
   - `PaymentRequest.forUpi("aarav@upi")`
   - to `PaymentRequest.forCashOnDelivery()` or `PaymentRequest.forCard("1234")`
- To demo payment failure handling: use `PaymentRequest.forCard("0000")` (decline rule in `CardPayment`).
