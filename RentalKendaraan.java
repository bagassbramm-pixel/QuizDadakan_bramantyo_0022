import java.util.Scanner;

public class RentalKendaraan {

    static final int TAMBAHAN_MOBIL_BESAR = 50000;
    static final int TAMBAHAN_MOTOR_SPORT = 25000;
    static final int BATAS_KURSI = 7;
    static final int MIN_HARI_DISKON = 5;
    static final int PERSEN_DISKON = 10;
    static final int MIN_HARI = 1;
    static final int MAKS_HARI = 30;

    static String[] nama = {"Toyota Avanza", "Honda Brio", "Honda Beat", "Yamaha R15", "Kawasaki Ninja"};
    static String[] jenis = {"Mobil", "Mobil", "Motor", "Motor", "Motor"};
    static String[] info = {"7 kursi", "5 kursi", "Matic", "Sport", "Sport"};
    static int[] kursi = {7, 5, 0, 0, 0}; // motor diisi 0
    static int[] harga = {350000, 300000, 80000, 150000, 200000};
    static int[] unit = {3, 0, 5, 2, 2};
    static String[] kondisi = {"Baik", "Baik", "Baik", "Rusak", "Baik"};

    static int berhasil = 0;
    static int gagal = 0;
    static int pendapatan = 0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nama petugas: ");
        String petugas = input.nextLine();
        int pilih;

        do {
            System.out.println();
            System.out.println("sistem kendaraan (petugas: " + petugas + ")");
            System.out.println("1. daftar kendaraan");
            System.out.println("2. sewa kendaraan");
            System.out.println("3. rekap transaksi");
            System.out.println("0. keluar");
            System.out.print("pilih menu: ");
            pilih = input.nextInt();
            input.nextLine(); 
            switch (pilih) {
                case 1:
                    tampilkanDaftar();
                    break;
                case 2:
                    sewaKendaraan(input);
                    break;
                case 3:
                    tampilkanRekap();
                    break;
                case 0:
                    System.out.println("terima kasih telah menggunakan sistem ini");
                    break;
                default:
                    System.out.println("menu tidak tersedia");
            }
        } while (pilih != 0);

        input.close();
    }

    static void tampilkanDaftar() {
        System.out.printf("%-3s %-16s %-6s %-8s %8s %5s %-7s%n",
                "No", "Nama", "Jenis", "Info", "Harga", "Unit", "Kondisi");
        for (int i = 0; i < nama.length; i++) {
            System.out.printf("%-3d %-16s %-6s %-8s %8d %5d %-7s%n",
                    i + 1, nama[i], jenis[i], info[i], harga[i], unit[i], kondisi[i]);
        }
    }

    static void sewaKendaraan(Scanner input) {
        System.out.print("Nama pelanggan    : ");
        String pelanggan = input.nextLine();
        System.out.print("Nomor kendaraan   : ");
        int nomor = input.nextInt();
        System.out.print("Lama sewa (hari)  : ");
        int hari = input.nextInt();
        input.nextLine();

        System.out.println();
        System.out.printf("Pelanggan  : %s%n", pelanggan);

        if (nomor < 1 || nomor > nama.length) {
            System.out.printf("Status     : GAGAL%n");
            System.out.printf("Alasan     : Nomor kendaraan tidak valid%n");
            gagal++;
            return;
        }

        int i = nomor - 1;
        System.out.printf("Kendaraan  : %s (%s, %s)%n", nama[i], jenis[i], info[i]);

        String hasil = cekSyarat(i, hari);
        if (hasil.equals("OK")) {
            int tambahan = cariTambahan(i);
            int total;
            if (tambahan > 0) {
                total = hitungBiaya(harga[i], hari, tambahan);
            } else {
                total = hitungBiaya(harga[i], hari);
            }

            unit[i]--;
            berhasil++;
            pendapatan += total;

            System.out.printf("Status     : BERHASIL%n");
            System.out.printf("Total      : Rp%d%n", total);
            System.out.printf("Sisa unit  : %d%n", unit[i]);
        } else {
            gagal++;
            System.out.printf("Status     : GAGAL%n");
            System.out.printf("Alasan     : %s%n", hasil);
        }
    }

    static int cariTambahan(int indeks) {
        if (jenis[indeks].equals("Mobil") && kursi[indeks] >= BATAS_KURSI) {
            return TAMBAHAN_MOBIL_BESAR;
        } else if (jenis[indeks].equals("Motor") && info[indeks].equals("Sport")) {
            return TAMBAHAN_MOTOR_SPORT;
        }
        return 0;
    }

    static int hitungBiaya(int harga, int hari) {
        int total = harga * hari;
        if (hari >= MIN_HARI_DISKON) {
            total -= total * PERSEN_DISKON / 100;
        }
        return total;
    }

    static int hitungBiaya(int harga, int hari, int tambahan) {
        return hitungBiaya(harga + tambahan, hari);
    }

    static String cekSyarat(int indeks, int hari) {
        if (unit[indeks] <= 0) {
            return "Unit kendaraan tidak tersedia";
        } else if (!kondisi[indeks].equals("Baik")) {
            return "Kondisi kendaraan tidak layak";
        } else if (hari < MIN_HARI || hari > MAKS_HARI) {
            return "Jumlah hari sewa tidak valid";
        }
        return "OK";
    }

    static void tampilkanRekap() {
        System.out.println("=== REKAP TRANSAKSI ===");
        System.out.printf("Transaksi berhasil : %d%n", berhasil);
        System.out.printf("Transaksi gagal    : %d%n", gagal);
        System.out.printf("Total pendapatan   : Rp%d%n", pendapatan);
    }
}