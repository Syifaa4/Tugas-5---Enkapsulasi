import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // objek
        Mahasiswa mhs = new Mahasiswa();
        Dosen dosen = new Dosen();
        MataKuliah mk = new MataKuliah();

        // input Mahasiswa
        System.out.println("=== INPUT DATA MAHASISWA ===");
        System.out.print("Nama Mahasiswa : ");
        mhs.setNama(input.nextLine());

        System.out.print("NIM            : ");
        mhs.setNim(input.nextLine());

        System.out.print("Jurusan        : ");
        mhs.setJurusan(input.nextLine());

        // input Dosen
        System.out.println("\n=== INPUT DATA DOSEN ===");
        System.out.print("Nama Dosen     : ");
        dosen.setNama(input.nextLine());

        System.out.print("NIDN           : ");
        dosen.setNidn(input.nextLine());

        System.out.print("Bidang         : ");
        dosen.setBidang(input.nextLine());

        // input Mata Kuliah
        System.out.println("\n=== INPUT DATA MATA KULIAH ===");
        System.out.print("Kode MK        : ");
        mk.setKodeMK(input.nextLine());

        System.out.print("Nama MK        : ");
        mk.setNamaMK(input.nextLine());

        System.out.print("SKS            : ");
        mk.setSks(input.nextInt());

        // output
        System.out.println("\n===== HASIL DATA =====");

        System.out.println("\n-- Mahasiswa --");
        mhs.tampilkanData();

        System.out.println("\n-- Dosen --");
        dosen.tampilkanData();

        System.out.println("\n-- Mata Kuliah --");
        mk.tampilkanData();

        input.close();
    }
}