import java.util.Scanner;

// 1. Abstraksi pada class Penumpang
abstract class Penumpang {
    protected String nama;
    protected String noTiket;

    public Penumpang(String nama, String noTiket) {
        this.nama = nama; //
        this.noTiket = noTiket; //
    }

    // Abstract method untuk menghitung harga tiket
    public abstract double hitungHargaTiket();

    public void tampilkanData() {
        System.out.println("Nama       : " + nama); //
        System.out.println("No Tiket   : " + noTiket); //
        System.out.println("Harga Tiket: Rp" + hitungHargaTiket()); //
    }

    // 2. Overloading pada method tampilkanData()
    public void tampilkanData(String status) {
        this.tampilkanData();
        System.out.println("Status     : " + status);
    }
}

// Subclass Penumpang Reguler
class PenumpangReguler extends Penumpang {
    public PenumpangReguler(String nama, String noTiket) {
        super(nama, noTiket); //
    }

    // 3. Overriding pada method hitungHargaTiket()
    @Override
    public double hitungHargaTiket() {
        return 50000.0; // Contoh harga tetap reguler
    }
}

// Subclass Penumpang VIP
class PenumpangVIP extends Penumpang {
    public PenumpangVIP(String nama, String noTiket) {
        super(nama, noTiket); //
    }

    // 3. Overriding pada method hitungHargaTiket()
    @Override
    public double hitungHargaTiket() {
        return 100000.0; // Contoh harga VIP
    }
}

// 4. Class Main untuk mengelola input dan output
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); //

        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();
        
        System.out.print("Masukkan No Tiket: ");
        String noTiket = input.nextLine();

        System.out.println("Pilih Tipe Penumpang (1. Reguler, 2. VIP): ");
        int pilihan = input.nextInt();

        Penumpang p;

        // Membedakan penumpang Reguler dan VIP
        if (pilihan == 1) {
            p = new PenumpangReguler(nama, noTiket);
        } else {
            p = new PenumpangVIP(nama, noTiket);
        }

        System.out.println("\n--- Data Penumpang ---");
        p.tampilkanData("Aktif"); // Memanggil method hasil overloading
        
        input.close();
    }
}