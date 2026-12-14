import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Exercise3 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int W = scanner.nextInt();

        int[] weights = new int[n];
        long[] values = new long[n];

        for (int i = 0; i < n; i++) {
            weights[i] = scanner.nextInt();
            values[i] = scanner.nextLong();
        }

        long[][] dp = new long[n + 1][W + 1];

        for (int i = 1; i <= n; i++) {
            int weight = weights[i - 1];
            long value = values[i - 1];

            for (int w = 1; w <= W; w++) {

                dp[i][w] = dp[i - 1][w];

                if (weight <= w) {
                    long withItem = dp[i - 1][w - weight] + value;

                    dp[i][w] = Math.max(dp[i][w], withItem);
                }
            }
        }

        System.out.println(dp[n][W]);

        List<Integer> selected = new ArrayList<>();
        int remaining = W;

        for (int i = n; i >= 1; i--) {
            if (dp[i][remaining] != dp[i - 1][remaining]) {
                selected.add(i - 1);

                remaining -= weights[i - 1];
            }
        }

        Collections.reverse(selected);

        for (int i = 0; i < selected.size(); i++) {

            if (i > 0) {
                System.out.print(" ");
            }

            System.out.print(selected.get(i));
        }

        System.out.println();
    }
}
