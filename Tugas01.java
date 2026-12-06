import java.util.Scanner;

public class Tugas01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah angka yang ingin dihitung (N): ");
        int N = sc.nextInt();

        System.out.println("Total dari " + N + " angka yang dimasukkan adalah: " + totalAngka(0, N));

        sc.close();
    }

    static int inputAngka(int N) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan angka ke-" + N + ": ");
        int angka = sc.nextInt();

        return angka;
    }

    static int totalAngka(int total, int N) {
        if (N == 0) {
            return total;
        } else {
            int angka = inputAngka(N);
            total += angka;
            return totalAngka(total, N - 1);
        }

    }
}
