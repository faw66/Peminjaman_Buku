import java.util.Scanner;
import java.util.*;

public class Mahasiswa {
    private String nim;
    private String nama;
    private List<Buku> daftarBuku;

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.daftarBuku = new ArrayList<>();
    }

    public void pinjam(Buku buku) {
        daftarBuku.add(buku);
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public List<Buku> getDaftarBuku() {
        return daftarBuku;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Masukkan NIM dan Nama Mahasiswa
        System.out.print("Nim     : ");
        String nim = sc.nextLine();
        System.out.print("Nama    : ");
        String nama = sc.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        //Peminjaman Buku
        System.out.print("Masukkan jumlah buku yang ingin dipinjam: ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= jumlah; i++) {
            System.out.println("=== Buku ke-" + i + " ===");
            System.out.print("Masukkan Nomor ISBN: ");
            String isbn = sc.nextLine();
            System.out.print("Judul   : ");
            String judul = sc.nextLine();

            Buku buku = new Buku(isbn, judul);
            mhs.pinjam(buku);
        }

        // Cetak Tampilan
        System.out.println("========================================================================================");
        System.out.println("Nim     : " + mhs.getNim());
        System.out.println("Nama    : " + mhs.getNama());
        System.out.println("----------------------------------------------------------------------------------------");
        System.out.println("| No |      ISBN            |      Judul                                               |");
        System.out.println("----------------------------------------------------------------------------------------");

        int no = 1;
        for (Buku buku : mhs.getDaftarBuku()) {
            System.out.printf("| %d  | %-20s | %-56s |\n", no++, buku.getIsbn(), buku.getjudul());
        }
        System.out.println("----------------------------------------------------------------------------------------");
    }
}
