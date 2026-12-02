import java.io.*;
import java.util.*;

class Main {

    static int[] selected;
    static List<List<Integer>> cowMap;
    static boolean[] visited;
    static int N, M;


    public static void main(String[] args) throws IOException {
        // 코드 작성

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        // Map<Integer, List<Integer>> cowMap = new HashMap<>();
        cowMap = new ArrayList<>();



        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            int num = Integer.parseInt(st.nextToken());

            List<Integer> arr = new ArrayList<>();

            for (int j = 0; j < num; j++) {
                arr.add(Integer.parseInt(st.nextToken()));
            }

            cowMap.add(arr);
        }

        // System.out.println(cowMap);

        // 축사가 선택 되었는지
        selected = new int[M + 1];
        Arrays.fill(selected, -1);

        for (int i = 0; i < N; i++) {

            List<Integer> wants = cowMap.get(i);

            visited = new boolean[M + 1];

            for (int room : wants) {

                if (visited[room]) {
                    continue;
                }

                visited[room] = true;

                if (selected[room] == -1 || assign(selected[room], room)) {
                    selected[room] = i;
                    break;
                }
            }
        }

        // System.out.println(Arrays.toString(selected));


        System.out.println(Arrays.stream(selected).filter(k -> k != -1).count());


    }

    public static boolean assign(int cow, int room) {
        List<Integer> wants = cowMap.get(cow);

        for (int num : wants) {

            if (visited[num]) {
                continue;
            }

            visited[num] = true;

            if (selected[num] == -1 || assign(selected[num], num)) {
                selected[num] = cow;
                return true;

            }
        }

        return false;
    }
}