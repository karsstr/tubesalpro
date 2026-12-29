package Pekan12;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Tubes {
    public static final Scanner input = new Scanner(System.in);

    // K7 - ArrayList
    public static final ArrayList<String> nama = new ArrayList<>();
    public static final ArrayList<String> tanggal = new ArrayList<>();
    public static final ArrayList<String> jenis = new ArrayList<>();
    public static final ArrayList<Integer> nominal = new ArrayList<>();

    // K3 - Function / method
    public static void tambahTransaksi() {
        System.out.print("Nama transaksi: ");
        String namaTransaksi = input.nextLine();

        System.out.print("Tanggal: ");
        String tanggalTransaksi = input.nextLine();

        System.out.print("Jenis (Pemasukan/Pengeluaran): ");
        String jenisTransaksi = input.nextLine();

        System.out.print("Nominal: ");
        int jumlah = input.nextInt();
        input.nextLine();

        if (!validasiInput(namaTransaksi, tanggalTransaksi, jenisTransaksi, jumlah)) {
            System.out.println("Input tidak valid!");
            return;
        }

        nama.add(namaTransaksi);
        tanggal.add(tanggalTransaksi);
        jenis.add(jenisTransaksi);
        nominal.add(jumlah);
        System.out.println("Transaksi berhasil disimpan!");
    }

    // K3 - Function / method
    public static boolean validasiInput(String namaTransaksi, String tanggalTransaksi,
            String jenisTransaksi, int jumlah) {
        if (namaTransaksi.isEmpty() || tanggalTransaksi.isEmpty()
                || jumlah <= 0 || jumlah > 5_000_000) {
            return false;
        }

        return jenisTransaksi.equalsIgnoreCase("Pemasukan")
                || jenisTransaksi.equalsIgnoreCase("Pengeluaran");
    }

    // K3 - Function / method
    public static double hitungRataRata(String bulan) {
        long totalPengeluaran = 0;
        int jumlahTransaksi = 0;

        for (int i = 0; i < nominal.size(); i++) {
            String tanggalTransaksi = tanggal.get(i);
            if (jenis.get(i).equalsIgnoreCase("Pengeluaran")
                    && tanggalTransaksi.length() > 3
                    && tanggalTransaksi.substring(3).equals(bulan)) {
                totalPengeluaran += nominal.get(i);
                jumlahTransaksi++;
            }
        }

        if (jumlahTransaksi == 0) {
            return 0;
        }

        return (double) totalPengeluaran / jumlahTransaksi;
    }

    // K3 - Function / method
    public static int hitungPemasukan() {
        int pemasukan = 0;

        for (int i = 0; i < nominal.size(); i++) {
            if (jenis.get(i).equalsIgnoreCase("Pemasukan")) {
                pemasukan += nominal.get(i);
            }
        }

        return pemasukan;
    }

    // K3 - Function / method | K7 - ArrayList
    public static ArrayList<Integer> ambilPengeluaran() {
        ArrayList<Integer> data = new ArrayList<>();

        for (int i = 0; i < nominal.size(); i++) {
            if (jenis.get(i).equalsIgnoreCase("Pengeluaran")) {
                data.add(nominal.get(i));
            }
        }

        return data;
    }

    // K3 - Function / method | K7 - ArrayList | K8 - Sorting
    public static void urutkanPengeluaran(ArrayList<Integer> data, int metode) {
        if (metode == 1) {
            bubbleSort2(data);
        } else {
            bubbleSort(data);
        }
        System.out.println("Hasil pengurutan: " + data);
    }

    // K3 - Function / method | K7 - ArrayList | K8 - Sorting | K9 - Binary search
    public static void cariPengeluaran(ArrayList<Integer> data, int cari) {
        bubbleSort(data);

        int hasil = binarySearch(data, cari);
        if (hasil == -1) {
            System.out.println("Pengeluaran tidak ditemukan!");
            return;
        }

        System.out.println("Pengeluaran ditemukan!");
        for (int i = 0; i < nominal.size(); i++) {
            if (jenis.get(i).equalsIgnoreCase("Pengeluaran")
                    && nominal.get(i) == cari) {
                System.out.println("Nama transaksi: " + nama.get(i));
                System.out.println("Tanggal: " + tanggal.get(i));
                System.out.println("Nominal: " + formatRupiah(cari));
            }
        }
    }

    // K3 - Function / method
    public static void tampilkanRekap() {
        int sisaSaldo = hitungSisaSaldo(hitungPemasukan(), ambilPengeluaran(), 0);
        tampilkanRekap(sisaSaldo);
    }

    // K3 - Function / method
    public static void tampilkanRekap(int sisaSaldo) {
        long pemasukan = 0;
        long pengeluaran = 0;

        System.out.println("\n=== REKAP TRANSAKSI ===");
        System.out.println("+-----+----------------------+------------+---------------+-----------------+");
        System.out.printf("| %-3s | %-20s | %-10s | %-13s | %15s |%n",
                "No", "Nama Transaksi", "Tanggal", "Jenis", "Nominal");
        System.out.println("+-----+----------------------+------------+---------------+-----------------+");

        for (int i = 0; i < nama.size(); i++) {
            int jumlah = nominal.get(i);
            System.out.printf("| %-3d | %-20.20s | %-10.10s | %-13.13s | %15s |%n",
                    i + 1, nama.get(i), tanggal.get(i), jenis.get(i), formatRupiah(jumlah));

            if (jenis.get(i).equalsIgnoreCase("Pemasukan")) {
                pemasukan += jumlah;
            } else {
                pengeluaran += jumlah;
            }
        }

        System.out.println("+-----+----------------------+------------+---------------+-----------------+");
        if (nama.isEmpty()) {
            System.out.println("Belum ada transaksi.");
        }
        System.out.println("Total pemasukan   : " + formatRupiah(pemasukan));
        System.out.println("Total pengeluaran : " + formatRupiah(pengeluaran));
        System.out.println("Sisa saldo        : " + formatRupiah(sisaSaldo));
    }

    // K3 - Function / method
    public static String formatRupiah(long jumlah) {
        NumberFormat format = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"));
        return "Rp" + format.format(jumlah);
    }

    // K3 - Function / method | K7 - ArrayList | K8 - Sorting
    public static void bubbleSort(ArrayList<Integer> data) {
        for (int i = 0; i < data.size() - 1; i++) {
            for (int j = 0; j < data.size() - 1 - i; j++) {
                if (data.get(j) > data.get(j + 1)) {
                    int sementara = data.get(j);
                    data.set(j, data.get(j + 1));
                    data.set(j + 1, sementara);
                }
            }
        }
    }

    public static void bubbleSort2(ArrayList<Integer> data) {
            for (int i = 0; i < data.size() - 1; i++) {
                for (int j = 0; j < data.size() - 1 - i; j++) {
                    if (data.get(j) < data.get(j + 1)) {
                        int sementara = data.get(j);
                        data.set(j, data.get(j + 1));
                        data.set(j + 1, sementara);
                    }
                }
            }
    }

    // K3 - Function / method | K7 - ArrayList | K9 - Binary search
    public static int binarySearch(ArrayList<Integer> data, int cari) {
        int awal = 0;
        int akhir = data.size() - 1;

        while (awal <= akhir) {
            int tengah = awal + (akhir - awal) / 2;

            if (data.get(tengah) == cari) {
                return tengah;
            } else if (data.get(tengah) < cari) {
                awal = tengah + 1;
            } else {
                akhir = tengah - 1;
            }
        }

        return -1;
    }

    // K3 - Function / method | K4 - Rekursif | K7 - ArrayList
    public static int hitungSisaSaldo(int saldo, ArrayList<Integer> pengeluaran, int indeks) {
        if (indeks == pengeluaran.size()) {
            return saldo;
        }
        return hitungSisaSaldo(saldo - pengeluaran.get(indeks), pengeluaran, indeks + 1);
    }

    // K3 - Function / method | K4 - Rekursif | K7 - ArrayList
    public static double hitungTotal(ArrayList<Integer> pengeluaran, int indeks) {
        if (indeks == 0) {
            return pengeluaran.get(0);
        }
        return pengeluaran.get(indeks) + hitungTotal(pengeluaran, indeks - 1);
    }

    // K3 - Function / method
    public static void main(String[] args) {
        int pilihan = 0;

        while (pilihan != 6) {
            System.out.println("\n+--------------------------------------+");
            System.out.println("|         MANAJEMEN KEUANGAN           |");
            System.out.println("+--------------------------------------+");
            System.out.println("| 1. Tambah Transaksi                  |");
            System.out.println("| 2. Hitung Rata-rata Pengeluaran      |");
            System.out.println("| 3. Urutkan Pengeluaran               |");
            System.out.println("| 4. Cari Pengeluaran                  |");
            System.out.println("| 5. Tampilkan Rekap                   |");
            System.out.println("| 6. Keluar                            |");
            System.out.println("+--------------------------------------+");
            System.out.print("Pilih menu (1-6): ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    tambahTransaksi();
                    break;
                case 2:
                    System.out.print("Bulan (MM-yyyy): ");
                    String bulan = input.nextLine();
                    System.out.println("Rata-rata: Rp" + hitungRataRata(bulan));
                    break;
                case 3:
                    System.out.print("Pilih metode pengurutan (1: Descending, 2: Ascending): ");
                    int a = input.nextInt();
                    input.nextLine();
                    if (a != 1 && a != 2) {
                        System.out.println("Pilihan tidak tersedia!");
                        break;
                    }
                    urutkanPengeluaran(ambilPengeluaran(), a);
                    break;
                case 4:
                    System.out.print("Nominal yang dicari: ");
                    int cari = input.nextInt();
                    input.nextLine();
                    cariPengeluaran(ambilPengeluaran(), cari);
                    break;
                case 5:
                    int sisaSaldo = hitungSisaSaldo(hitungPemasukan(), ambilPengeluaran(), 0);
                    tampilkanRekap(sisaSaldo);
                    break;
                case 6:
                    System.out.println("Program selesai!");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia!");
            }
        }

        input.close();
    }
}
