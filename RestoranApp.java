import java.util.ArrayList;
import java.util.Scanner;

class MenuItem {
    String nama;
    double harga;
    String kategori;

    MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

public class RestoranApp {
    static Scanner input = new Scanner(System.in);
    static ArrayList<MenuItem> menu = new ArrayList<>();

    public static void main(String[] args) {

        menu.add(new MenuItem("Nasi Goreng", 25000, "makanan"));
        menu.add(new MenuItem("Ayam Geprek", 22000, "makanan"));
        menu.add(new MenuItem("Es Teh", 5000, "minuman"));
        menu.add(new MenuItem("Jus Jeruk", 10000, "minuman"));

        while (true) {
            System.out.println("\n==== APLIKASI RESTORAN ====");
            System.out.println("1. Menu Pelanggan (Pemesanan)");
            System.out.println("2. Menu Pengelolaan (Owner)");
            System.out.println("3. Keluar");
            System.out.print("Pilih Menu: ");

            String pilih = input.nextLine();

            switch (pilih) {
                case "1":
                    menuPelanggan();
                    break;
                case "2":
                    menuOwner();
                    break;
                case "3":
                    System.out.println("Terima kasih!");
                    return;
                default:
                    System.out.println("Input tidak valid");
            }
        }
    }

    static void tampilkanMenu() {
        System.out.println("\n==== Daftar Menu ====");
        for (int i = 0; i < menu.size(); i++) {
            MenuItem m = menu.get(i);
            System.out.printf("%d. %s - Rp %.0f (%s)\n", i + 1, m.nama, m.harga, m.kategori);
        }
    }

    static void menuPelanggan() {
        System.out.println("\n==== Menu Restoran ====");
        tampilkanMenu();

        ArrayList<MenuItem> pesananItem = new ArrayList<>();
        ArrayList<Integer> pesananQty = new ArrayList<>();

        while (true) {
            System.out.print("\nMasukkan nama menu (atau 'selesai'): ");
            String nama = input.nextLine();

            if (nama.equalsIgnoreCase("selesai"))
                break;

            MenuItem item = cariMenu(nama);
            if (item == null) {
                System.out.println("Menu tidak ditemukan, coba lagi.");
                continue;
            }

            System.out.print("Jumlah: ");
            int qty = Integer.parseInt(input.nextLine());

            pesananItem.add(item);
            pesananQty.add(qty);
        }

        cetakStruk(pesananItem, pesananQty);
    }

    static void cetakStruk(ArrayList<MenuItem> items, ArrayList<Integer> qty) {
        System.out.println("\n====== STRUK PEMBAYARAN ======");

        double subtotal = 0;
        int totalMinuman = 0;

        for (int i = 0; i < items.size(); i++) {
            MenuItem m = items.get(i);
            int jumlah = qty.get(i);
            double total = m.harga * jumlah;

            System.out.printf("%s x%d = Rp %.0f\n", m.nama, jumlah, total);

            subtotal += total;

            if (m.kategori.equalsIgnoreCase("minuman"))
                totalMinuman += jumlah;
        }

        int gratis = 0;
        if (subtotal > 50000 && totalMinuman >= 2) {
            gratis = totalMinuman / 2;
        }

        double diskon = subtotal > 100000 ? subtotal * 0.10 : 0;

        double pajak = subtotal * 0.10;
        double service = 20000;
        double totalAkhir = subtotal + pajak + service - diskon;

        System.out.println("---------------------------------------");
        System.out.printf("Subtotal: Rp %.0f\n", subtotal);
        System.out.printf("Pajak 10%%: Rp %.0f\n", pajak);
        System.out.printf("Service Charge: Rp %.0f\n", service);

        if (diskon > 0)
            System.out.printf("Diskon 10%%: -Rp %.0f\n", diskon);

        if (gratis > 0)
            System.out.println("Promo Beli 1 Gratis 1 Minuman: Gratis " + gratis + " item");

        System.out.println("---------------------------------------");
        System.out.printf("TOTAL BAYAR: Rp %.0f\n", totalAkhir);
        System.out.println("=======================================");
    }

    static void menuOwner() {
        while (true) {
            System.out.println("\n=== MENU PENGELOLA RESTORAN ===");
            System.out.println("1. Tampilkan Menu");
            System.out.println("2. Tambah Menu");
            System.out.println("3. Ubah Harga Menu");
            System.out.println("4. Hapus Menu");
            System.out.println("5. Kembali");
            System.out.print("Pilih: ");

            String pilih = input.nextLine();

            switch (pilih) {
                case "1":
                    tampilkanMenu();
                    break;
                case "2":
                    tambahMenu();
                    break;
                case "3":
                    ubahHarga();
                    break;
                case "4":
                    hapusMenu();
                    break;
                case "5":
                    return;
                default:
                    System.out.println("Input tidak valid");
            }
        }
    }

    static void tambahMenu() {
        System.out.print("Nama menu baru: ");
        String nama = input.nextLine();

        System.out.print("Harga: ");
        double harga = Double.parseDouble(input.nextLine());

        System.out.print("Kategori (makanan/minuman): ");
        String kategori = input.nextLine();

        menu.add(new MenuItem(nama, harga, kategori));
        System.out.println("Menu baru berhasil ditambahkan!");
    }

    static void ubahHarga() {
        tampilkanMenu();
        System.out.print("Pilih nomor menu: ");
        int idx = Integer.parseInt(input.nextLine()) - 1;

        if (idx < 0 || idx >= menu.size()) {
            System.out.println("Pilihan tidak valid!");
            return;
        }

        System.out.print("Ingin ubah harga menu ini? (Ya/Tidak): ");
        String konfirmasi = input.nextLine();
        if (!konfirmasi.equalsIgnoreCase("Ya")) {
            System.out.println("Dibatalkan.");
            return;
        }

        System.out.print("Harga baru: ");
        double hargaBaru = Double.parseDouble(input.nextLine());

        menu.get(idx).harga = hargaBaru;
        System.out.println("Harga berhasil diubah!");
    }

    static void hapusMenu() {
        tampilkanMenu();
        System.out.print("Pilih nomor menu: ");

        int idx = Integer.parseInt(input.nextLine()) - 1;

        if (idx < 0 || idx >= menu.size()) {
            System.out.println("Pilihan tidak valid!");
            return;
        }

        System.out.print("Yakin ingin hapus menu ini? (Ya/Tidak): ");
        String konfirmasi = input.nextLine();

        if (!konfirmasi.equalsIgnoreCase("Ya")) {
            System.out.println("Dibatalkan.");
            return;
        }

        menu.remove(idx);
        System.out.println("Menu berhasil dihapus!");
    }

    static MenuItem cariMenu(String nama) {
        for (MenuItem m : menu) {
            if (m.nama.equalsIgnoreCase(nama))
                return m;
        }
        return null;
    }
}
