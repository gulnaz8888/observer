public class ClothingItem {
    private final String id;
    private final String name;
    private final String size;
    private final double price;

    public ClothingItem(String id, String name, String size, double price) {
        this.id = id;
        this.name = name;
        this.size = size;
        this.price = price;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getSize() { return size; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return String.format("%s (id=%s, size=%s, price=%.2f)", name, id, size, price);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ClothingItem)) return false;
        ClothingItem that = (ClothingItem) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}