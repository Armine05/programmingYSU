import java.util.Scanner;

public class Problem13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Մուտքագրեք առաջին թիվը՝ ");
        double a = input.nextDouble();

        System.out.print("Մուտքագրեք երկրորդ թիվը՝ ");
        double b = input.nextDouble();

        System.out.print("Մուտքագրեք երրորդ թիվը՝ ");
        double c = input.nextDouble();

        double max = a;

        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }

        System.out.println("Մեծագույն թիվը՝ " + max);
        input.close();
    }
}
