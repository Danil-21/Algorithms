import java.util.Scanner;

public class Exercise2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int target = scanner.nextInt();

        boolean[] dp = new boolean[target + 1];

        dp[0] = true;

        for (int i = 0; i < n; i++) {
            int weight = scanner.nextInt();

            for (int sum = target; sum >= weight; sum--) {
                if (dp[sum - weight]) {
                    dp[sum] = true;
                }
            }
        }

        if (dp[target]) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
