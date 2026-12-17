package Pekan12;

import java.util.Scanner;

public class Coba2 {

    public void tampilData(int[] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }

    public void BinarySearch(int[] data, int target) {
        int lo = 0;
        int hi = data.length - 1;
        boolean found = false;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (data[mid] == target) {
                System.out.println(target+"ditemukan pada indeks: " + mid);
                found = true;
                break;
            } else if (data[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        if (!found) {
            System.out.println(target+" tidak ditemukan.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Coba2 searcher = new Coba2();
        int[] data = {15000, 50000, 75000, 120000, 200000, 400000}; // Data harus sudah diurutkan
        System.out.println("Data Array:");
        searcher.tampilData(data);
        System.out.print("Masukkan Data yang akan dicari: ");
        int target = scanner.nextInt();
        searcher.BinarySearch(data, target);
        scanner.close();
    }
}