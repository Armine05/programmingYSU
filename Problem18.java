import java.util.Scanner;

public class Problem18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Մուտքագրեք ոչ բացասական ամբողջ թիվը՝ ");
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("Ֆակտորիալը սահմանված չէ բացասական թվերի համար։");
        } else {
            long factorial = 1;

            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }

            System.out.println(number + "! = " + factorial);
        }

        input.close();
    }
}
