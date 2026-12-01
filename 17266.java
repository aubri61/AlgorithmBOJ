import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        // 코드 작성
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int M = Integer.parseInt(br.readLine());

        // 0부터 N까지 -> 마지막: N
        int[] road = new int[N + 1];
        int[] light = new int[M];

        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < M; i++) {
            int x = Integer.parseInt(st.nextToken());
            // road[x] = 1;
            light[i] = x;
        }

        // System.out.printf("light: %s%n", Arrays.toString(light));

        int first = light[0];
        int last = N - light[M - 1];

        int max = Math.max(first, last);

        // System.out.printf("첫 간격: %d, 뒤 간격: %d 최소 가로등길이(max) : %d%n", first, last,
        // max);

        for (int i = 0; i < M - 1; i++) {
            int cur = light[i];
            int next = light[i + 1];

            max = Math.max(max, (int) Math.ceil(((double) next - cur) / 2));
        }

        System.out.println(max);
    }
}