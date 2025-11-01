public interface Observer {
    void update(String message);
    void update(ClothingItem item, String message);
    String getName();
}