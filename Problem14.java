import java.util.Scanner;

public class Problem14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Մուտքագրեք տարին՝ ");
        int year = input.nextInt();

        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println("Տարին նահանջ տարի է։");
        } else {
            System.out.println("Տարին նահանջ տարի չէ։");
        }

        input.close();
    }
}
