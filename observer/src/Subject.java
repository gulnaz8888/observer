public interface Subject {
    void registerObserver(Observer observer);
    void unregisterObserver(Observer observer);
    void notifyObservers(String message);
    void notifyObservers(ClothingItem item, String message);
    List<Observer> getObservers();
}