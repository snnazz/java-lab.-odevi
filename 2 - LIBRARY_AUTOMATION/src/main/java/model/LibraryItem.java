package model;

public abstract class LibraryItem {
    private int id;
    private String name;
    private boolean isAvailable;

    // Constructor'ı 3 parametreli hale getirdik (ItemManager ile uyum için)
    public LibraryItem(int id, String name, boolean isAvailable) {
        this.id = id;
        this.name = name;
        this.isAvailable = isAvailable;
    }

    // Alternatif Constructor: Yeni ürün eklerken kolaylık sağlar
    public LibraryItem(int id, String name) {
        this(id, name, true);
    }

    // Getter ve Setterlar
    public int getId() { return id; }
    public String getName() { return name; }

    // GUI tarafındaki i.isAvailable() çağrılarını bu metot karşılar
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
}