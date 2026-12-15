import java.util.Scanner;

public class Problem5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Մուտքագրեք ուղղանկյան երկարությունը՝ ");
        double length = input.nextDouble();

        System.out.print("Մուտքագրեք ուղղանկյան լայնությունը՝ ");
        double width = input.nextDouble();

        System.out.println("Ուղղանկյան մակերեսը՝ " + (length * width));
        input.close();
    }
}
