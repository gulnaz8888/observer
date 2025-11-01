public class Customer implements Observer {
    private final String name;
    private final String preferredSize;

    public Customer(String name, String preferredSize) {
        this.name = name;
        this.preferredSize = preferredSize;
    }

    @Override
    public void update(String message) {
        System.out.printf("Customer %s received message: %s%n", name, message);
    }

    @Override
    public void update(ClothingItem item, String message) {
        boolean interested = preferredSize == null || preferredSize.equalsIgnoreCase(item.getSize());
        if (interested) {
            System.out.printf("Customer %s RECEIVED: %s -> Item: %s%n", name, message, item);
        } else {
            System.out.printf("Customer %s ignored notification for item %s%n", name, item.getName());
        }
    }

    @Override
    public String getName() {
        return name;
    }
}