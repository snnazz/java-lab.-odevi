package model;

public class Magazine extends LibraryItem {
    private int pageNumber;
    private String brand;
    // Not: isAvailable alanını LibraryItem içerisinde tanımladıysan burada tekrar yazmana gerek yok.
    // Ancak LibraryItem sadece id ve name alıyorsa bu yapı kalabilir.
    private boolean isAvailable;

    public Magazine(int id, String name, int pageNumber, String brand, boolean isAvailable) {
        super(id, name);
        this.pageNumber = pageNumber;
        this.brand = brand;
        this.isAvailable = isAvailable;
    }

    // --- Getter Metotları ---
    public int getPageNumber() { return pageNumber; }
    public String getBrand() { return brand; }

    // --- Müsaitlik Durumu ---
    // Bu metot isItemAvailable olarak da isimlendirilebilir, ancak isAvailable standarttır.
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    // LibraryMainFrame içindeki loadItems metodunda i.isAvailable() çağrısı yapıldığı için
    // üst sınıfta bu metodun abstract olarak tanımlanması veya burada düzgün çalışması gerekir.
}