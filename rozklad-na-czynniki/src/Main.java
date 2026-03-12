import static java.lang.Math.sqrt;

public class Main {
    static int x = 39;
    public static void main(String[] args) {
        int i =  2;
        System.out.print(x + " = ");
        while(true)
        {
            if(x % i == 0)
            {
                x /= i;
                System.out.print(i);

                if(x <= 1)
                    break;
                else
                    System.out.print(" * ");
            }
            else
                i++;
        }
    }
}