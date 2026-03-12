import java.util.Scanner;

public class Main {
    static int a;
    static int b;
    static int r;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj a: ");
        a = sc.nextInt();
        System.out.print("Podaj b: ");
        b = sc.nextInt();

        while(b != 0) {
            r = a % b;
            a = b;
            b = r;
        }

        System.out.println("NWD = " + a);
    }
}