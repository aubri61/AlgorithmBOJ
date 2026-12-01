import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        // 코드 작성
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int Q = Integer.parseInt(st.nextToken());

        // TODO: 0인 경우(n이 1일때. q가 1일때도 체크 ㄱㄱ)

        // 1번부터 N번까지 노드는 배열[] 로 접근. 각 노드별 리스트내부는 (노드 번호, 유사도)
        Map<Integer, Integer>[] graph = new HashMap[N + 1];
        for (int i = 1; i <= N; i++) {
            graph[i] = new HashMap<>();
        }

        for (int i = 0; i < N - 1; i++) {
            st = new StringTokenizer(br.readLine());
            int node1 = Integer.parseInt(st.nextToken());
            int node2 = Integer.parseInt(st.nextToken());
            int usado = Integer.parseInt(st.nextToken());

            graph[node1].put(node2, usado);
            graph[node2].put(node1, usado);

            // graph[node1].add(new int[] { node2, usado });
            // graph[node2].add(new int[] { node1, usado });
        }

        System.out.println(Arrays.deepToString(graph));

        // 노드별로 연결해서 업뎃하기
        for (int i = 1; i <= N; i++) {
            Deque<int[]> path = new ArrayDeque<>();

            Map<Integer, Integer> curNode = graph[i];
            for (Map.Entry<Integer, Integer> entry : curNode.entrySet()) {
                path.push(new int[] { entry.getKey(), entry.getValue() });
            }

            while (!path.isEmpty()) {
                int[] pop = path.pop();

                if (curNode.containsKey(pop[0])) {
                    continue;
                }

                Map<Integer, Integer> popNode = graph[pop[0]];
                curNode.put(pop[0], Math.min(pop[1], ));
                // TODO: 여기 최소값 하는 거붜 다시

                for (Map.Entry<Integer, Integer> entry : popNode.entrySet()) {

                    path.push(new int[] { entry.getKey(), entry.getValue() });
                }
            }

            System.out.printf("que: %s%n", Arrays.deepToString(path.toArray()));

        }

        // 질문 읽기
        for (int i = 0; i < Q; i++) {
            st = new StringTokenizer(br.readLine());
            int k = Integer.parseInt(st.nextToken());
            int node = Integer.parseInt(st.nextToken());

        }
    }
}