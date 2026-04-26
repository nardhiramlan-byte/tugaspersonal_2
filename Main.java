package main;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LinkedList list = new LinkedList();
        int pilihan;

        do {
            System.out.println("===== SISTEM DATA BUKU =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Hapus Buku");
            System.out.println("3. Cari Buku");
            System.out.println("4. Lihat Semua Buku");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();
            System.out.print("\n");
            
            switch (pilihan) {
                case 1:
                    System.out.print("Kode Buku : ");
                    String kode = input.nextLine();

                    System.out.print("Judul Buku: ");
                    String judul = input.nextLine();

                    System.out.print("Penulis   : ");
                    String penulis = input.nextLine();

                    list.tambahDiAkhir(kode, judul, penulis);
                    System.out.print("Buku Berhasil ditambahkan!\n");
                    break;

                case 2:
                    System.out.print("Masukkan kode buku yang dihapus: ");
                    String kodeHapus = input.nextLine();
                    list.hapus(kodeHapus);
                    break;

                case 3:
                    System.out.print("Masukkan kode buku yang dicari: ");
                    String kodeCari = input.nextLine();
                    list.cari(kodeCari);
                    break;

                case 4:
                    list.tampilkan();
                    System.out.println("Total buku: " + list.hitungTotal());
                    break;

                case 5:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

            System.out.println();

        } while (pilihan != 5);

        input.close();
    }
}