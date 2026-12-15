import java.util.Scanner;

public class Problem12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Մուտքագրեք առաջին թիվը՝ ");
        double a = input.nextDouble();

        System.out.print("Մուտքագրեք երկրորդ թիվը՝ ");
        double b = input.nextDouble();

        if (a > b) {
            System.out.println("Մեծագույնը՝ " + a);
        } else if (b > a) {
            System.out.println("Մեծագույնը՝ " + b);
        } else {
            System.out.println("Թվերը հավասար են։");
        }

        input.close();
    }
}
