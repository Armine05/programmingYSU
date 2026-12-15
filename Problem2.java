import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Մուտքագրեք ձեր անունը՝ ");
        String name = input.nextLine();

        System.out.println("Բարև, " + name + "։");
        input.close();
    }
}
