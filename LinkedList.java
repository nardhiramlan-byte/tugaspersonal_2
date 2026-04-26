package main;

public class LinkedList {
    Node head;

    // Tambah di awal
    public void tambahDiAwal(String kode, String judul, String penulis) {
        Node newNode = new Node(kode, judul, penulis);
        newNode.next = head;
        head = newNode;
    }
    
    // Tambah di akhir
    public void tambahDiAkhir(String kode, String judul, String penulis) {
        Node newNode = new Node(kode, judul, penulis);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // Hapus berdasarkan kode buku
    public void hapus(String kode) {
        if (head == null) {
            System.out.println("Data kosong");
            return;
        }

        if (head.kodeBuku.equals(kode)) {
            head = head.next;
            System.out.println("Buku berhasil dihapus");
            return;
        }

        Node temp = head;
        while (temp.next != null && !temp.next.kodeBuku.equals(kode)) {
            temp = temp.next;
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
            System.out.println("Buku berhasil dihapus");
        } else {
            System.out.println("Buku tidak ditemukan");
        }
    }

    // Cari buku
    public void cari(String kode) {
        Node temp = head;

        while (temp != null) {
        	 if (head.kodeBuku.equals(kode)) {
                System.out.println("Buku ditemukan:");
                System.out.println("Kode   : " + temp.kodeBuku);
                System.out.println("Judul  : " + temp.judulBuku);
                System.out.println("Penulis: " + temp.penulis);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Buku tidak ditemukan");
    }

    // Tampilkan semua buku
    public void tampilkan() {
        if (head == null) {
            System.out.println("Data kosong");
            return;
        }
        Node temp = head;   
        while (temp != null) {
            System.out.print("Kode   : " + temp.kodeBuku);
            System.out.print(" | Judul  : " + temp.judulBuku);
            System.out.println(" | Penulis: " + temp.penulis);
            System.out.println("----------------------");
            temp = temp.next;
        }
    }
    //hitung total buku
    public int hitungTotal() {
        int jumlah = 0;
        Node temp = head;

        while (temp != null) {
            jumlah++;
            temp = temp.next;
        }

        return jumlah;
    }
}
