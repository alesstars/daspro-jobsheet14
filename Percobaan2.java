import java.util.Scanner;

public class Percobaan2 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int bilangan, pangkat;

        System.out.print("Bilangan yang dihitung: ");
        bilangan = sc.nextInt();

        System.out.print("Pangkat: ");
        pangkat = sc.nextInt();

        System.out.println("Hasil: " + hitungPangkat(bilangan, pangkat));

        System.out.println("hitungPangkat(" + bilangan + ", " + pangkat + ") = " + hitungPangkat(bilangan, pangkat));

        int hasil = 1;
        for (int i = 1; i <= pangkat; i++) {
            System.out.print(bilangan + "x");
            hasil *= bilangan;
        }

        System.out.print("1 = " + hasil);

        sc.close();
    }

    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * hitungPangkat(x, y - 1));
        }
    }
}
