public class Main {
    public static void main(String[] args) {
        ClothingStore store = new ClothingStore("TrendyThreads");

        Customer alice = new Customer("Alice", "M");
        Customer bob = new Customer("Bob", null);
        Customer carol = new Customer("Carol", "S");

        store.registerObserver(alice);
        store.registerObserver(bob);
        store.registerObserver(carol);

        ClothingItem shirt = new ClothingItem("001", "White T-Shirt", "M", 19.99);
        ClothingItem jacket = new ClothingItem("002", "Denim Jacket", "L", 59.99);
        ClothingItem dress = new ClothingItem("003", "Red Dress", "S", 49.99);

        store.addNewItem(shirt);
        store.addNewItem(jacket);
        store.addNewItem(dress);

        System.out.println("--- Putting item 001 on sale ---");
        store.putItemOnSale("001", 14.99);

        System.out.println("--- Unsubscribing Carol and adding a new item ---");
        store.unregisterObserver(carol);

        ClothingItem hoodie = new ClothingItem("004", "Grey Hoodie", "M", 39.99);
        store.addNewItem(hoodie);
    }
}