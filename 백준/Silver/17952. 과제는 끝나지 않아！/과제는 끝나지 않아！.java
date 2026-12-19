import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        
        int n = Integer.parseInt(br.readLine());
        int[] scores = new int[n];
        int[] remaining = new int[n];
        int top = -1;
        int total = 0;

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());

            if (st.nextToken().charAt(0) == '1') {
                top++;
                scores[top] = Integer.parseInt(st.nextToken());
                remaining[top] = Integer.parseInt(st.nextToken());
            }

            if (top < 0) continue;

            remaining[top]--;

            if (remaining[top] == 0) {
                total += scores[top];
                top--;
            }
        }

        System.out.println(total);
    }
}
