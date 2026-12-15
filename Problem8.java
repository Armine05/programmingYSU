import java.util.Scanner;

public class Problem8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Մուտքագրեք առաջին թիվը՝ ");
        double a = input.nextDouble();

        System.out.print("Մուտքագրեք երկրորդ թիվը՝ ");
        double b = input.nextDouble();

        System.out.print("Մուտքագրեք երրորդ թիվը՝ ");
        double c = input.nextDouble();

        double average = (a + b + c) / 3;
        System.out.println("Երեք թվերի միջին թվաբանականը՝ " + average);
        input.close();
    }
}
