import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        boolean[] dp = new boolean[N + 1];
        dp[1] = true;

        for(int i = 1; i <= M; i++) {
            st = new StringTokenizer(br.readLine());

            for(int j = 1; j <= N; j++) {
                int road = Integer.parseInt(st.nextToken());

                if(road == 1) {
                    dp[j] = dp[j] || dp[j - 1];
                } else {
                    dp[j] = false;
                }
            }
        }

        System.out.println(dp[N] ? "Yes" : "No");
    }
}
