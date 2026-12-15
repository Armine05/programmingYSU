import java.util.Scanner;

public class Problem11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Մուտքագրեք թիվը՝ ");
        double number = input.nextDouble();

        if (number > 0) {
            System.out.println("Թիվը դրական է։");
        } else if (number < 0) {
            System.out.println("Թիվը բացասական է։");
        } else {
            System.out.println("Թիվը զրո է։");
        }

        input.close();
    }
}
