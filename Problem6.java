import java.util.Scanner;

public class Problem6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Մուտքագրեք ուղղանկյան երկարությունը՝ ");
        double length = input.nextDouble();

        System.out.print("Մուտքագրեք ուղղանկյան լայնությունը՝ ");
        double width = input.nextDouble();

        System.out.println("Ուղղանկյան պարագիծը՝ " + (2 * (length + width)));
        input.close();
    }
}
