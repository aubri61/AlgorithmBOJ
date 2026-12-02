import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        // 코드 작성

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[][] board = new int[N][N];

        Map<Integer, List<Integer>> rowMap = new HashMap<>();
        Map<Integer, List<Integer>> colMap = new HashMap<>();

        for (int i = 0; i < K; i++) {
            st = new StringTokenizer(br.readLine());
            int row = Integer.parseInt(st.nextToken()) - 1;
            int col = Integer.parseInt(st.nextToken()) - 1;

            board[row][col] = 1;

            rowMap.computeIfAbsent(row, k -> new ArrayList<>()).add(col);
            colMap.computeIfAbsent(col, k -> new ArrayList<>()).add(row);
        }

        System.out.println(Arrays.deepToString(board));

        System.out.printf("rowMap: %s%n", rowMap);
        System.out.printf("colMap: %s%n", colMap);

    }
}