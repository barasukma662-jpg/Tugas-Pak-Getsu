import java.util.Scanner;

public class Biodata {
    public static void main(String[] args) {
        // Membuat objek Scanner untuk membaca input dari keyboard
        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT BIODATA ===");

        // Mengambil input teks (String)
        System.out.print("Masukkan Nama Lengkap  : ");
        String nama = input.nextLine();

        System.out.print("Masukkan Tempat Lahir : ");
        String tempatLahir = input.nextLine();

        System.out.print("Masukkan Tanggal Lahir: ");
        String tanggalLahir = input.nextLine();

        // Mengambil input angka (int)
        System.out.print("Masukkan Umur (Tahun) : ");
        int umur = input.nextInt();
        input.nextLine(); // Consume newline agar input berikutnya tidak terlewati

        System.out.print("Masukkan Jenis Kelamin: ");
        String jenisKelamin = input.nextLine();

        System.out.print("Masukkan Alamat       : ");
        String alamat = input.nextLine();

        System.out.print("Masukkan Hobi         : ");
        String hobi = input.nextLine();

        // Mengambil input angka desimal (double)
        System.out.print("Masukkan Tinggi Badan (cm): ");
        double tinggiBadan = input.nextDouble();

        System.out.println("\n=================================");
        System.out.println("          BIODATA DIRI           ");
        System.out.println("=================================");
        System.out.println("Nama Lengkap  : " + nama);
        System.out.println("Tempat/Tgl    : " + tempatLahir + ", " + tanggalLahir);
        System.out.println("Umur          : " + umur + " Tahun");
        System.out.println("Jenis Kelamin : " + jenisKelamin);
        System.out.println("Alamat        : " + alamat);
        System.out.println("Hobi          : " + hobi);
        System.out.println("Tinggi Badan  : " + tinggiBadan + " cm");
        System.out.println("=================================");

        // Menutup scanner
        input.close();
    }
}