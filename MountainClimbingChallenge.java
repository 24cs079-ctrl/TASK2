import java.util.Scanner;

public class MountainClimbingChallenge {

    public static int countWays(int n, int[] memo) {
        if (n == 1) {
            return 1;
        }
        if (n == 2) {
            return 2;
        }
        if (memo[n] != -1) {
            return memo[n];
        }

        memo[n] = countWays(n - 1, memo) + countWays(n - 2, memo);
        return memo[n];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] memo = new int[n + 2];
        for (int i = 0; i < memo.length; i++) {
            memo[i] = -1;
        }

        System.out.println(countWays(n, memo));
        sc.close();
    }
}
