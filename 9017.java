import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        // 코드 작성

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine()); // test case 갯수

        for (int i = 0; i < T; i++) {
            Map<Integer, List<Integer>> map = new HashMap<>();

            int N = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());

            for (int j = 0; j < N; j++) {
                int cur = Integer.parseInt(st.nextToken());
                map.computeIfAbsent(cur, k -> new ArrayList<>()).add(j + 1);
            }

            int minKey = 0;
            int minVal = Integer.MAX_VALUE;
            int min5 = Integer.MAX_VALUE;

            List<Integer> out = new ArrayList<>();

            // 빠질 애들 먼저 처리
            for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
                List<Integer> vals = entry.getValue();

                if (vals.size() < 6) {
                    out.addAll(vals);
                }
            }

            for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
                int key = entry.getKey();
                List<Integer> vals = entry.getValue();

                int sum = 0;

                if (vals.size() < 6) {
                    continue;
                }

                int cur5 = 0;

                for (int x = 0; x < 6; x++) {
                    int num = vals.get(x);

                    int lessCount = (int) out.stream().filter(k -> k < num).count();

                    if (x < 4) {
                        sum += num - lessCount;
                    }
                    if (x == 4) {
                        cur5 = num - lessCount;
                    }

                }

                if (sum < minVal) {
                    minVal = sum;
                    minKey = key;
                    min5 = cur5;
                } else if (sum == minVal) {

                    if (cur5 < min5) {
                        minKey = key;
                        min5 = cur5;
                    }
                }

            }

            System.out.println(minKey);

        }

    }
}