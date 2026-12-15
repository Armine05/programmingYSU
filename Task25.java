import java.util.Scanner;

public class Task25 {
    // 25. Գեներացրեք Ֆիբոնաչիի հաջորդականությունը:
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Քանի՞ անդամ տպել: ");
        int count = scanner.nextInt();

        long a = 0, b = 1;
        System.out.print("Ֆիբոնաչիի հաջորդականությունը՝ ");
        for (int i = 0; i < count; i++) {
            System.out.print(a + " ");
            long next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
        scanner.close();
    }
}
