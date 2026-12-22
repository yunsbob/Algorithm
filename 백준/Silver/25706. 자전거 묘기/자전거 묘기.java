import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int N = Integer.parseInt(br.readLine());
        st = new StringTokenizer(br.readLine());
        int[] height = new int[N + 1];
        int[] dp = new int[N + 1];

        for(int i = 1; i <= N; i++) {
            height[i] = Integer.parseInt(st.nextToken());
        }

        for(int i = N; i >= 1; i--) {
            int next = i + height[i] + 1;

            dp[i] = next <= N ? dp[next] + 1 : 1;
        }


        for(int i = 1; i <= N; i++) {
            sb.append(dp[i]).append(" ");
        }

        System.out.println(sb.toString());
    }
}
