public class Task27 {
    // 27. Գտեք զանգվածի ամենամեծ տարրը:
    public static void main(String[] args) {
        int[] numbers = {12, 45, 7, 23, 89, 34, 56, 3, 91, 18};

        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.println("Ամենամեծ տարրը՝ " + max);
    }
}
