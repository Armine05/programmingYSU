import java.util.Scanner;

public class Task22 {
    // 22. Ստուգեք՝ թիվը պալինդրոմ է, թե ոչ:
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Մուտքագրեք թիվը: ");
        int num = scanner.nextInt();

        if (num < 0) {
            System.out.println(num + "-ը պալինդրոմ չէ:");
        } else {
            int original = num;
            int reversed = 0;
            int n = num;

            while (n > 0) {
                reversed = reversed * 10 + (n % 10);
                n /= 10;
            }

            if (original == reversed) {
                System.out.println(original + "-ը պալինդրոմ է:");
            } else {
                System.out.println(original + "-ը պալինդրոմ չէ:");
            }
        }
        scanner.close();
    }
}
