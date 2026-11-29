import java.util.Scanner;

public class Main {
    static final int MIN_BUKU = 5;   // jumlah data minimal yang disarankan

    // Menampilkan menu utama
    static void tampilMenu() {
        System.out.println("===== SISTEM DATA BUKU =====");
        System.out.println("1. Tambah Buku");
        System.out.println("2. Hapus Buku");
        System.out.println("3. Cari Buku");
        System.out.println("4. Lihat Semua Buku");
        System.out.println("5. Keluar");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LinkedList daftar = new LinkedList();
        int pilih = 0;

        tampilMenu();   // menu ditampilkan sekali di awal

        while (pilih != 5) {
            System.out.println();
            System.out.print("Pilih menu: ");
            try {
                pilih = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                pilih = 0;
            }

            switch (pilih) {
                case 1:
                    // ---- Tambah buku (push di akhir) ----
                    System.out.print("Masukkan Kode Buku: ");
                    String kode = input.nextLine().trim();
                    System.out.print("Masukkan Judul: ");
                    String judul = input.nextLine().trim();
                    System.out.print("Masukkan Penulis: ");
                    String penulis = input.nextLine().trim();

                    // Validasi input
                    if (kode.isEmpty() || judul.isEmpty() || penulis.isEmpty()) {
                        System.out.println("Gagal! Semua data wajib diisi.");
                    } else if (kode.length() > 5) {
                        System.out.println("Gagal! Kode buku maksimal 5 karakter.");
                    } else if (daftar.cari(kode) != null) {
                        System.out.println("Gagal! Kode buku sudah terdaftar.");
                    } else {
                        daftar.push(kode, judul, penulis);
                        System.out.println("Data berhasil ditambahkan!");
                    }
                    break;

                case 2:
                    // ---- Hapus buku terakhir (pop) ----
                    Node terhapus = daftar.pop();
                    if (terhapus == null) {
                        System.out.println("Tidak ada data untuk dihapus.");
                    } else {
                        System.out.println("Buku terakhir berhasil dihapus: "
                                + terhapus.kodeBuku + " - " + terhapus.judul);
                    }
                    break;

                case 3:
                    // ---- Cari buku berdasarkan kode ----
                    System.out.print("Masukkan Kode Buku: ");
                    Node hasil = daftar.cari(input.nextLine().trim());
                    if (hasil == null) {
                        System.out.println("Buku tidak ditemukan.");
                    } else {
                        System.out.println("Buku ditemukan!");
                        System.out.println("Kode: " + hasil.kodeBuku);
                        System.out.println("Judul: " + hasil.judul);
                        System.out.println("Penulis: " + hasil.penulis);
                    }
                    break;

                case 4:
                    // ---- Tampilkan semua buku ----
                    daftar.tampilkan();
                    break;

                case 5:
                    // ---- Keluar (beri peringatan bila data kurang dari minimal) ----
                    int jumlah = daftar.getSize();
                    if (jumlah < MIN_BUKU) {
                        System.out.println("Peringatan: data buku baru " + jumlah
                                + ", minimal " + MIN_BUKU + " buku.");
                    }
                    System.out.println("Terima kasih, program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid, silakan pilih 1-5.");
                    tampilMenu();
            }
        }
        input.close();
    }
}