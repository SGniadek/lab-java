import java.util.Scanner;
import static java.lang.Math.sqrt;

public class Main {
    static double a;
    static double b;
    static double c;
    public static void main(String[] args) {
        System.out.print("Podaj a: ");
        Scanner sc = new Scanner(System.in);
        a = sc.nextDouble();

        System.out.print("Podaj b: ");
        b = sc.nextDouble();

        System.out.print("Podaj c: ");
        c = sc.nextDouble();

        double delta = b*b - 4*a*c;
        double x1, x2;

        if(delta > 0)
        {
            x1 = (-b - sqrt(delta)) / 2*a;
            x2 = (-b + sqrt(delta)) / 2*a;

            System.out.print("Dwa rozwiązania rzeczywiste:\nx1 = " + x1 + "\nx2 = " + x2 + "\n");
        }
        else if(delta == 0)
        {
            x1 = -b / 2*a;

            System.out.print("Jedno rozwiązanie rzeczywiste:\nx0 = " + x1 + "\n");
        }
        else
        {
            System.out.println("Brak rozwiązań rzeczywistych.");
        }
    }
}