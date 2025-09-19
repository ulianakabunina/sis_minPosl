import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        System.out.print("Введите длину последовательности: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Длина последовательности должна быть минимум 2");
            return;
        }

        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = rnd.nextInt(10000) + 1;
        }

        System.out.println("Сгенерированная последовательность:");
        System.out.println(Arrays.toString(nums));

        int minEl = Integer.MAX_VALUE;
        for (int num : nums) {
            if (num < minEl) {
                minEl = num;
            }
        }

        int count = 0;
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length - 1; i++) {
            int a = nums[i];
            int b = nums[i + 1];

            if (a % 16 == minEl || b % 16 == minEl) {
                count++;
                int sum = a + b;
                if (sum > maxSum) {
                    maxSum = sum;
                }
            }
        }

        if (count == 0) {
            System.out.println("Подходящих пар нет: 0 0");
        } else {
            System.out.println("Количество пар: " + count);
            System.out.println("Максимальная сумма: " + maxSum);
        }
    }
}
