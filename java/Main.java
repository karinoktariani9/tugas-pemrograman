// File: Main.java
// NIM: 052057318
// Tugas Praktik 1 - Aplikasi Restoran

import java.util.Scanner;

public class Main {

    // ============================================================
    // DATA MENU RESTORAN
    // ============================================================
    static Menu[] daftarMakanan = {
        new Menu("Nasi Padang",        25000, "makanan"),
        new Menu("Nasi Goreng Spesial",22000, "makanan"),
        new Menu("Ayam Bakar",         30000, "makanan"),
        new Menu("Mie Goreng",         18000, "makanan"),
        new Menu("Soto Ayam",          20000, "makanan"),
    };

    static Menu[] daftarMinuman = {
        new Menu("Es Teh Manis",        5000, "minuman"),
        new Menu("Jus Alpukat",        15000, "minuman"),
        new Menu("Es Jeruk",            8000, "minuman"),
        new Menu("Kopi Susu",          12000, "minuman"),
        new Menu("Air Mineral",         4000, "minuman"),
    };

    // ============================================================
    // METHOD: Tampilkan Daftar Menu
    // ============================================================
    static void tampilkanMenu() {
        System.out.println("============================================");
        System.out.println("        SELAMAT DATANG DI RESTO 052        ");
        System.out.println("============================================");
        System.out.println("\n--- MENU MAKANAN ---");
        System.out.printf("%-4s %-25s %s%n", "No", "Nama Menu", "Harga");
        System.out.println("--------------------------------------------");
        for (int i = 0; i < daftarMakanan.length; i++) {
            System.out.printf("%-4d %s%n", (i + 1), daftarMakanan[i]);
        }

        System.out.println("\n--- MENU MINUMAN ---");
        System.out.printf("%-4s %-25s %s%n", "No", "Nama Menu", "Harga");
        System.out.println("--------------------------------------------");
        for (int i = 0; i < daftarMinuman.length; i++) {
            System.out.printf("%-4d %s%n", (i + 1 + daftarMakanan.length), daftarMinuman[i]);
        }
        System.out.println("============================================");
    }

    // ============================================================
    // METHOD: Cari Menu berdasarkan nama (case-insensitive)
    // ============================================================
    static Menu cariMenu(String namaCari) {
        for (Menu m : daftarMakanan) {
            if (m.getNama().equalsIgnoreCase(namaCari.trim())) return m;
        }
        for (Menu m : daftarMinuman) {
            if (m.getNama().equalsIgnoreCase(namaCari.trim())) return m;
        }
        return null;
    }

    // ============================================================
    // METHOD: Terima Pesanan (maks 4 menu)
    // ============================================================
    static String[] pesananNama    = new String[4];
    static int[]    pesananJumlah  = new int[4];
    static double[] pesananHarga   = new double[4];
    static String[] pesananKategori= new String[4];
    static int jumlahPesanan = 0;

    static void terimaPesanan(Scanner sc) {
        System.out.println("\nMasukkan pesanan Anda (format: Nama Menu = Jumlah)");
        System.out.println("Ketik 'selesai' untuk mengakhiri pemesanan.");
        System.out.println("Maksimal 4 menu.\n");

        jumlahPesanan = 0;

        // Pesanan 1
        if (jumlahPesanan < 4) {
            System.out.print("Pesanan 1: ");
            String input1 = sc.nextLine().trim();
            if (!input1.equalsIgnoreCase("selesai") && !input1.isEmpty()) {
                prosesPesanan(input1, jumlahPesanan);
                jumlahPesanan++;
            }
        }

        // Pesanan 2
        if (jumlahPesanan < 4 && jumlahPesanan == 1) {
            System.out.print("Pesanan 2 (atau 'selesai'): ");
            String input2 = sc.nextLine().trim();
            if (!input2.equalsIgnoreCase("selesai") && !input2.isEmpty()) {
                prosesPesanan(input2, jumlahPesanan);
                jumlahPesanan++;
            }
        }

        // Pesanan 3
        if (jumlahPesanan < 4 && jumlahPesanan == 2) {
            System.out.print("Pesanan 3 (atau 'selesai'): ");
            String input3 = sc.nextLine().trim();
            if (!input3.equalsIgnoreCase("selesai") && !input3.isEmpty()) {
                prosesPesanan(input3, jumlahPesanan);
                jumlahPesanan++;
            }
        }

        // Pesanan 4
        if (jumlahPesanan == 3) {
            System.out.print("Pesanan 4 (atau 'selesai'): ");
            String input4 = sc.nextLine().trim();
            if (!input4.equalsIgnoreCase("selesai") && !input4.isEmpty()) {
                prosesPesanan(input4, jumlahPesanan);
                jumlahPesanan++;
            }
        }
    }

    static void prosesPesanan(String input, int index) {
        // Format: "Nama Menu = Jumlah"
        if (input.contains("=")) {
            String[] parts = input.split("=");
            String namaPesan = parts[0].trim();
            int qty = Integer.parseInt(parts[1].trim());

            Menu menu = cariMenu(namaPesan);
            if (menu != null) {
                pesananNama[index]     = menu.getNama();
                pesananJumlah[index]   = qty;
                pesananHarga[index]    = menu.getHarga();
                pesananKategori[index] = menu.getKategori();
                System.out.println("  ✓ Ditambahkan: " + menu.getNama() + " x" + qty);
            } else {
                System.out.println("  ✗ Menu '" + namaPesan + "' tidak ditemukan. Dilewati.");
                pesananNama[index] = null;
            }
        } else {
            System.out.println("  ✗ Format salah. Gunakan: Nama Menu = Jumlah");
            pesananNama[index] = null;
        }
    }

    // ============================================================
    // METHOD: Hitung Total Biaya & Cetak Struk
    // ============================================================
    static void cetakStruk() {
        System.out.println("\n============================================");
        System.out.println("            STRUK PEMBAYARAN               ");
        System.out.println("              RESTO 052                     ");
        System.out.println("============================================");
        System.out.printf("%-20s %5s %12s %12s%n", "Item", "Qty", "Harga/item", "Subtotal");
        System.out.println("--------------------------------------------");

        double totalKeseluruhan = 0;
        boolean adaMinuman = false;
        String namaMinumanGratis = null;
        double hargaMinumanGratis = 0;

        // Cetak tiap item pesanan
        // Pesanan index 0
        if (jumlahPesanan >= 1 && pesananNama[0] != null) {
            double sub0 = pesananHarga[0] * pesananJumlah[0];
            totalKeseluruhan += sub0;
            System.out.printf("%-20s %5d %12.0f %12.0f%n",
                pesananNama[0], pesananJumlah[0], pesananHarga[0], sub0);
            if (pesananKategori[0].equals("minuman")) {
                adaMinuman = true;
                if (namaMinumanGratis == null) {
                    namaMinumanGratis = pesananNama[0];
                    hargaMinumanGratis = pesananHarga[0];
                }
            }
        }

        // Pesanan index 1
        if (jumlahPesanan >= 2 && pesananNama[1] != null) {
            double sub1 = pesananHarga[1] * pesananJumlah[1];
            totalKeseluruhan += sub1;
            System.out.printf("%-20s %5d %12.0f %12.0f%n",
                pesananNama[1], pesananJumlah[1], pesananHarga[1], sub1);
            if (pesananKategori[1].equals("minuman")) {
                adaMinuman = true;
                if (namaMinumanGratis == null) {
                    namaMinumanGratis = pesananNama[1];
                    hargaMinumanGratis = pesananHarga[1];
                }
            }
        }

        // Pesanan index 2
        if (jumlahPesanan >= 3 && pesananNama[2] != null) {
            double sub2 = pesananHarga[2] * pesananJumlah[2];
            totalKeseluruhan += sub2;
            System.out.printf("%-20s %5d %12.0f %12.0f%n",
                pesananNama[2], pesananJumlah[2], pesananHarga[2], sub2);
            if (pesananKategori[2].equals("minuman")) {
                adaMinuman = true;
                if (namaMinumanGratis == null) {
                    namaMinumanGratis = pesananNama[2];
                    hargaMinumanGratis = pesananHarga[2];
                }
            }
        }

        // Pesanan index 3
        if (jumlahPesanan >= 4 && pesananNama[3] != null) {
            double sub3 = pesananHarga[3] * pesananJumlah[3];
            totalKeseluruhan += sub3;
            System.out.printf("%-20s %5d %12.0f %12.0f%n",
                pesananNama[3], pesananJumlah[3], pesananHarga[3], sub3);
            if (pesananKategori[3].equals("minuman")) {
                adaMinuman = true;
                if (namaMinumanGratis == null) {
                    namaMinumanGratis = pesananNama[3];
                    hargaMinumanGratis = pesananHarga[3];
                }
            }
        }

        System.out.println("--------------------------------------------");
        System.out.printf("%-38s %12.0f%n", "Total Keseluruhan:", totalKeseluruhan);

        // ---- STRUKTUR KEPUTUSAN: DISKON & PENAWARAN ----

        double diskon = 0;
        double minumanGratisNilai = 0;

        // Diskon 10% jika total > Rp 100.000
        if (totalKeseluruhan > 100000) {
            diskon = totalKeseluruhan * 0.10;
            System.out.printf("%-38s %12.0f%n", "Diskon 10%:", -diskon);
        }

        // Beli 1 gratis 1 minuman jika total > Rp 50.000
        if (totalKeseluruhan > 50000 && adaMinuman && namaMinumanGratis != null) {
            minumanGratisNilai = hargaMinumanGratis;
            System.out.printf("%-38s %12.0f%n",
                "Promo BOGO (" + namaMinumanGratis + "):", -minumanGratisNilai);
        }

        double totalSetelahDiskon = totalKeseluruhan - diskon - minumanGratisNilai;
        double pajak = totalSetelahDiskon * 0.10;
        double biayaPelayanan = 20000;
        double grandTotal = totalSetelahDiskon + pajak + biayaPelayanan;

        // Tampilkan diskon jika ada
        if (diskon > 0 || minumanGratisNilai > 0) {
            System.out.printf("%-38s %12.0f%n", "Total Setelah Diskon/Promo:", totalSetelahDiskon);
        }

        System.out.printf("%-38s %12.0f%n", "Pajak 10%:", pajak);
        System.out.printf("%-38s %12.0f%n", "Biaya Pelayanan:", biayaPelayanan);
        System.out.println("============================================");
        System.out.printf("%-38s %12.0f%n", "GRAND TOTAL:", grandTotal);
        System.out.println("============================================");

        // Informasi skenario yang berlaku
        if (totalKeseluruhan > 100000) {
            System.out.println("  ★ Selamat! Anda mendapat DISKON 10%");
        }
        if (totalKeseluruhan > 50000 && adaMinuman && namaMinumanGratis != null) {
            System.out.println("  ★ Promo BOGO: 1 " + namaMinumanGratis + " GRATIS!");
        }
        if (totalKeseluruhan <= 50000) {
            System.out.println("  (Belanja > Rp 50.000 untuk dapat promo minuman gratis)");
        }
        if (totalKeseluruhan <= 100000) {
            System.out.println("  (Belanja > Rp 100.000 untuk dapat diskon 10%)");
        }

        System.out.println("\n        Terima kasih telah berkunjung!    ");
        System.out.println("============================================");
    }

    // ============================================================
    // METHOD MAIN
    // ============================================================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        tampilkanMenu();
        terimaPesanan(sc);

        if (jumlahPesanan == 0) {
            System.out.println("Tidak ada pesanan. Program selesai.");
        } else {
            cetakStruk();
        }

        sc.close();
    }
}
