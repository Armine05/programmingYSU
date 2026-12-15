import java.util.Scanner;

public class Problem20 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Մուտքագրեք ամբողջ թիվը՝ ");
        long number = input.nextLong();

        long temp = Math.abs(number);
        int count = 0;

        if (temp == 0) {
            count = 1;
        } else {
            while (temp > 0) {
                count++;
                temp /= 10;
            }
        }

        System.out.println("Թվի թվանշանների քանակը՝ " + count);
        input.close();
    }
}
