**List of Design Patterns used:**

| Sr. No | Pattern Category | Pattern Name |
| :--- | :--- | :--- |
| **1** | **Creational** | Factory Method Pattern |
| **2** | **Structural** | Decorator Pattern |
| **3** | **Behavioral** | Observer Pattern |

---

### **Application Abstract:**
The **Spice Hub** application is a console-based food ordering system demonstrating robust and scalable software architecture using standard Design Patterns. It provides users with an interactive interface to select food items (Pizza, Burgers, Fries) and dynamically customize them with addons (like Extra Cheese, Extra Spicy, or Cold Drinks). 

Behind the scenes, the system utilizes the **Decorator Pattern** to add these customizations dynamically without altering existing object structures. When finalizing an order, the system implements the **Factory Method Pattern** to seamlessly switch and instantiate the appropriate payment gateways (UPI, Credit/Debit Card, Cash on Delivery) based on the user's choice. Finally, the **Observer Pattern** is heavily utilized to dispatch real-time status updates directly to both the User and the Restaurant as the order transitions through several lifecycles (Placed, Paid, Preparing, Delivered).

---

### **Code Snippets:**

#### 1. Creational: Factory Method Pattern
*(This pattern allows the flexible creation of different payment mechanisms.)*

**PaymentFactoryRegistry.java:**
```java
public static PaymentFactoryRegistry defaultRegistry() {
    Map<PaymentType, PaymentFactory> map = new EnumMap<>(PaymentType.class);
    // Dynamically registering valid factories
    map.put(PaymentType.CARD, new CardPaymentFactory());
    map.put(PaymentType.UPI, new UpiPaymentFactory());
    map.put(PaymentType.CASH_ON_DELIVERY, new CashOnDeliveryFactory());
    return new PaymentFactoryRegistry(map);
}
```
**PaymentFactory.java (Base Factory):**
```java
public abstract class PaymentFactory {
    public final Payment createPayment(Order order, PaymentRequest request) {
        validate(request);
        return doCreatePayment(order, request); // Handled by subclass
    }
    protected abstract Payment doCreatePayment(Order order, PaymentRequest request);
}
```

#### 2. Structural: Decorator Pattern
*(This pattern wraps food items inside decorator classes to easily stack add-ons and prices.)*

**FoodItemDecorator.java (Base Decorator):**
```java
public abstract class FoodItemDecorator implements FoodItem {
    protected final FoodItem baseItem;

    protected FoodItemDecorator(FoodItem baseItem) {
        this.baseItem = Objects.requireNonNull(baseItem, "baseItem");
    }
}
```
**ExtraCheese.java (Concrete Decorator):**
```java
public final class ExtraCheese extends FoodItemDecorator {
    public ExtraCheese(FoodItem baseItem) {
        super(baseItem);
    }

    @Override
    public String getDescription() {
        return baseItem.getDescription() + " + Extra Cheese";
    }

    @Override
    public double getCost() {
        return baseItem.getCost() + 30.00;
    }
}
```

#### 3. Behavioral: Observer Pattern
*(This pattern notifies users and restaurants uniformly whenever the order status updates.)*

**OrderObserver.java (Observer Interface):**
```java
public interface OrderObserver {
    void onStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus);
}
```
**Order.java (The Observable Subject):**
```java
public void updateStatus(OrderStatus newStatus) {
    OrderStatus oldStatus = this.status;
    this.status = newStatus;
    
    // Notify all registered observers (User, Restaurant)
    for (OrderObserver observer : observers) {
        observer.onStatusChanged(this, oldStatus, newStatus);
    }
}
```
