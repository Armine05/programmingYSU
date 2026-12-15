import java.util.Scanner;

public class Problem7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Մուտքագրեք ջերմաստիճանը Ցելսիուսով՝ ");
        double celsius = input.nextDouble();

        double fahrenheit = celsius * 9 / 5 + 32;
        System.out.println("Ջերմաստիճանը Ֆարենհայտով՝ " + fahrenheit);
        input.close();
    }
}
