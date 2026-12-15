import java.util.Scanner;

public class Problem9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Մուտքագրեք առաջին ամբողջ թիվը՝ ");
        int a = input.nextInt();

        System.out.print("Մուտքագրեք երկրորդ ամբողջ թիվը՝ ");
        int b = input.nextInt();

        int temp = a;
        a = b;
        b = temp;

        System.out.println("Փոխանակումից հետո՝");
        System.out.println("Առաջին թիվը՝ " + a);
        System.out.println("Երկրորդ թիվը՝ " + b);
        input.close();
    }
}
