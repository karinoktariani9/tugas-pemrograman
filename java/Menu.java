// File: Menu.java
// NIM: 052057318

public class Menu {
    private String nama;
    private double harga;
    private String kategori; // "makanan" atau "minuman"

    public Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public String getKategori() {
        return kategori;
    }

    @Override
    public String toString() {
        return String.format("%-25s Rp %,.0f", nama, harga);
    }
}
