import java.io.*;
import java.util.*;

class Main {

    static int N, M;
    static List<List<Integer>> matches;
    static boolean[] visited;
    static int[] selected;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        matches = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            List<Integer> arr = new ArrayList<>();
            int num = Integer.parseInt(st.nextToken());

            for (int j = 0; j < num; j++) {
                arr.add(Integer.parseInt(st.nextToken()));
            }

            matches.add(arr);
        }


        selected = new int[M + 1];
        Arrays.fill(selected, -1);


        int count = 0;

        for (int i = 0; i < N; i++) {
            visited = new boolean[M + 1];

            if (dfs(i)) {
                count++;
            }
        }

        System.out.println(count);

    }

    static boolean dfs(int person) {


        List<Integer> works = matches.get(person);

        for (int work : works) {

            if (visited[work]) {
                continue;
            }
            visited[work] = true;

            if ((selected[work] == -1 || dfs(selected[work]))) {

                selected[work] = person;
                return true;
            }
        }

        return false;
    }
}