public class Task29 {
    // 29. Հաշվեք զանգվածի տարրերի միջին արժեքը:
    public static void main(String[] args) {
        int[] numbers = {12, 45, 7, 23, 89, 34, 56, 3, 91, 18};

        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }

        double average = (double) sum / numbers.length;
        System.out.println("Տարրերի միջին արժեքը՝ " + average);
    }
}
