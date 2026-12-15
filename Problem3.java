import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Մուտքագրեք առաջին ամբողջ թիվը՝ ");
        int a = input.nextInt();

        System.out.print("Մուտքագրեք երկրորդ ամբողջ թիվը՝ ");
        int b = input.nextInt();

        System.out.println("Գումարը՝ " + (a + b));
        input.close();
    }
}
