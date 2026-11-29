// Single Linked List untuk daftar buku perpustakaan
public class LinkedList {
    private Node head;   // node pertama
    private int size;    // jumlah buku

    public LinkedList() {
        head = null;
        size = 0;
    }

    public boolean isEmpty() { return head == null; }
    public int getSize() { return size; }

    // PUSH: menambahkan buku baru di AKHIR daftar
    public void push(String kode, String judul, String penulis) {
        Node baru = new Node(kode, judul, penulis);
        if (head == null) {
            head = baru;                 // daftar masih kosong
        } else {
            Node bantu = head;
            while (bantu.next != null) { // telusuri sampai node terakhir
                bantu = bantu.next;
            }
            bantu.next = baru;           // sambungkan di akhir
        }
        size++;
    }

    // POP: menghapus buku TERAKHIR, mengembalikan node yang dihapus
    // (mengembalikan null jika daftar kosong)
    public Node pop() {
        if (head == null) {
            return null;
        }
        Node terhapus;
        if (head.next == null) {         // hanya ada satu node
            terhapus = head;
            head = null;
        } else {
            Node bantu = head;
            while (bantu.next.next != null) { // berhenti di node sebelum terakhir
                bantu = bantu.next;
            }
            terhapus = bantu.next;
            bantu.next = null;           // putus node terakhir
        }
        size--;
        return terhapus;
    }

    // CARI: mencari buku berdasarkan kode (tidak peduli huruf besar/kecil)
    public Node cari(String kode) {
        Node bantu = head;
        while (bantu != null) {
            if (bantu.kodeBuku.equalsIgnoreCase(kode)) {
                return bantu;
            }
            bantu = bantu.next;
        }
        return null;
    }

    // TAMPIL: menampilkan semua buku sesuai urutan input + total buku
    public void tampilkan() {
        if (head == null) {
            System.out.println("Daftar buku kosong.");
        } else {
            System.out.println("Daftar Buku:");
            Node bantu = head;
            while (bantu != null) {
                System.out.println("Kode: " + bantu.kodeBuku + " | Judul: " + bantu.judul
                        + " | Penulis: " + bantu.penulis);
                bantu = bantu.next;
            }
        }
        System.out.println("Total Buku: " + size);
    }
}