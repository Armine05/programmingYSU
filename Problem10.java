import java.util.Scanner;

public class Problem10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Մուտքագրեք ամբողջ թիվը՝ ");
        int number = input.nextInt();

        if (number % 2 == 0) {
            System.out.println("Թիվը զույգ է։");
        } else {
            System.out.println("Թիվը կենտ է։");
        }
        input.close();
    }
}
