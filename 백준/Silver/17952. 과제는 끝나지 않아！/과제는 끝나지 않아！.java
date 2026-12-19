import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {
    public static class Problem {
        int score, time;

        public Problem(int score, int time) {
            this.score = score;
            this.time = time;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int N = Integer.parseInt(br.readLine());
        int i = 0;
        int total = 0;
        Deque<Problem> stack = new ArrayDeque<>();

        while(i++ < N) {
            st = new StringTokenizer(br.readLine());
            int status = Integer.parseInt(st.nextToken());
            
            if(status == 1) {
                int score = Integer.parseInt(st.nextToken());
                int time = Integer.parseInt(st.nextToken());
                stack.push(new Problem(score, time));
            }

            if(!stack.isEmpty() && --stack.peek().time == 0) {
                total += stack.pop().score;
            }
        }

        System.out.println(total);
    }
}
