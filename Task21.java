import java.util.Scanner;

public class Task21 {
    // 21. Շրջեք թվի թվանշանների հերթականությունը
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Մուտքագրեք թիվը: ");
        int num = scanner.nextInt();

        int sign = num < 0 ? -1 : 1;
        int n = Math.abs(num);
        int reversed = 0;

        while (n > 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n /= 10;
        }

        reversed *= sign;
        System.out.println("Շրջված թիվը՝ " + reversed);
        scanner.close();
    }
}
