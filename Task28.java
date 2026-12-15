public class Task28 {
    // 28. Գտեք զանգվածի ամենափոքր տարրը:
    public static void main(String[] args) {
        int[] numbers = {12, 45, 7, 23, 89, 34, 56, 3, 91, 18};

        int min = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        System.out.println("Ամենափոքր տարրը՝ " + min);
    }
}
