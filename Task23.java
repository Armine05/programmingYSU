import java.util.Scanner;

public class Task23 {
    // 23. Ստուգեք՝ թիվը պարզ թիվ է, թե ոչ:
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Մուտքագրեք թիվը: ");
        int num = scanner.nextInt();

        boolean isPrime = true;
        if (num <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println(num + "-ը պարզ թիվ է:");
        } else {
            System.out.println(num + "-ը պարզ թիվ չէ:");
        }
        scanner.close();
    }
}
