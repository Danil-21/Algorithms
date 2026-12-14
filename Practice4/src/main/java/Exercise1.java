import java.util.Scanner;

public class Exercise1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int rows = scanner.nextInt();
        int cols = scanner.nextInt();

        long[][] dp = new long[rows][cols];

        for (int r = 0; r < rows; r++) {
            String line = scanner.next();

            for (int c = 0; c < cols; c++) {

                if (line.charAt(c) == '#') {
                    dp[r][c] = 0;
                    continue;
                }

                if (r == 0 && c == 0) {
                    dp[r][c] = 1;
                    continue;
                }

                if (r > 0) {
                    dp[r][c] += dp[r - 1][c];
                }

                if (c > 0) {
                    dp[r][c] += dp[r][c - 1];
                }
            }
        }

        System.out.println(dp[rows - 1][cols - 1]);
    }
}
