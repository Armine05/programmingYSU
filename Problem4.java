import java.util.Scanner;

public class Problem4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Մուտքագրեք առաջին թիվը՝ ");
        double a = input.nextDouble();

        System.out.print("Մուտքագրեք երկրորդ թիվը՝ ");
        double b = input.nextDouble();

        System.out.println("Արտադրյալը՝ " + (a * b));
        input.close();
    }
}
