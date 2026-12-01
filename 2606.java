import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        // 코드 작성

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int K = Integer.parseInt(br.readLine());

        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < K; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int v1 = Integer.parseInt(st.nextToken());
            int v2 = Integer.parseInt(st.nextToken());

            map.computeIfAbsent(v1, k -> new ArrayList<>()).add(v2);
            map.computeIfAbsent(v2, k -> new ArrayList<>()).add(v1);
        }

        // System.out.println(map);

        boolean[] visited = new boolean[N + 1];

        Deque<Integer> path = new ArrayDeque<>();

        path.push(1);
        visited[1] = true;
        int count = 0;

        while (!path.isEmpty()) {

            int node = path.pop();

            List<Integer> edges = map.getOrDefault(node, new ArrayList<>());

            for (int num : edges) {
                if (!visited[num]) {
                    path.push(num);
                    visited[num] = true;
                    count++;
                }
            }
        }

        System.out.println(count);
    }
}