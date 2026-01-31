package app;

public class NumbersUtil {

    public static void processNumbers(int[] numbers) {
        if (numbers == null || numbers.length == 0) return;

        for (int number : numbers) {
            if (number > 0) {
                System.out.println(number);
            }
        }
    }

    public static void printPositiveNumbers(int[] numbers) {
        if (numbers == null) return;

        for (int n : numbers) {
            if (n > 0) {
                System.out.println(n);
            }
        }
    }

    public static int divide(int a, int b) {
        if (b == 0) return 0;
        return a / b;
    }
}
