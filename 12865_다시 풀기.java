import java.io.*;
import java.util.*;

class Main {
    static List<int[]> arr = new ArrayList<>();
    static int N, K, max;
    static int[] selected;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());


        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            int w = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            arr.add(new int[] { w, v });
        }

        max = 0;

        selected = new int[N];

        for (int i = 0; i < N; i++) {
            selected[i] = 1;

            dfs(i, 0, 0);
            selected[i] = 0;
        }

        System.out.println(max);

    }

    static void dfs(int idx, int weightSum, int valSum) {

        int[] cur = arr.get(idx);

        if (idx == N - 1) {
            if (weightSum + cur[0] <= K) {
                max = Math.max(max, valSum + cur[1]);

            } else {
                max = Math.max(max, valSum);
            }

            return;
        }

        selected[idx + 1] = 1;
        if (weightSum + cur[0] <= K) {


            dfs(idx + 1, weightSum + cur[0], valSum + cur[1]);

        }
        dfs(idx + 1, weightSum, valSum);

        selected[idx + 1] = 0;

    }
}