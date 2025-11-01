public class ClothingStore implements Subject {
    private final String name;
    private final List<Observer> observers;
    private final List<ClothingItem> inventory;

    public ClothingStore(String name) {
        this.name = name;
        this.observers = new ArrayList<>();
        this.inventory = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer observer) {
        if (observer == null) return;
        if (!observers.contains(observer)) observers.add(observer);
    }

    @Override
    public void unregisterObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer o : new ArrayList<>(observers)) o.update(message);
    }

    @Override
    public void notifyObservers(ClothingItem item, String message) {
        for (Observer o : new ArrayList<>(observers)) o.update(item, message);
    }

    @Override
    public List<Observer> getObservers() {
        return Collections.unmodifiableList(observers);
    }

    public void addNewItem(ClothingItem item) {
        if (item == null) return;
        inventory.add(item);
        String message = String.format("[%s] New arrival: %s", name, item);
        notifyObservers(item, message);
    }

    public void putItemOnSale(String itemId, double newPrice) {
        for (ClothingItem item : inventory) {
            if (item.getId().equals(itemId)) {
                ClothingItem discounted = new ClothingItem(item.getId(), item.getName(), item.getSize(), newPrice);
                String message = String.format("[%s] Sale: %s now %.2f", name, discounted.getName(), discounted.getPrice());
                notifyObservers(discounted, message);
                return;
            }
        }
        notifyObservers(String.format("[%s] Sale attempt: item %s not found", name, itemId));
    }

    public List<ClothingItem> getInventory() {
        return Collections.unmodifiableList(inventory);
    }
}