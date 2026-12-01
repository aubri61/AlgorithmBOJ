import java.io.*;
import java.util.*;

class Main {
    public static final int[][] DIRS = new int[][] { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };

    public static void main(String[] args) throws IOException {
        // 코드 작성
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int C = Integer.parseInt(st.nextToken());
        int R = Integer.parseInt(st.nextToken());

        int[][] board = new int[R][C];
        // int[][] days = new int[R][C];

        // for (int[] row : days) {
        // Arrays.fill(row, -1);
        // }

        List<int[]> tomatoes = new ArrayList<>();

        for (int i = 0; i < R; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < C; j++) {
                int num = Integer.parseInt(st.nextToken());
                board[i][j] = num;

                if (num == 1) {
                    tomatoes.add(new int[] { i, j });
                }
            }
        }


        Queue<int[]> que = new ArrayDeque<>();

        for (int i = 0; i < tomatoes.size(); i++) {
            int[] tomato = tomatoes.get(i);
            que.offer(new int[] { tomato[0], tomato[1], 0 });
            // days[tomato[0]][tomato[1]] = 0;
        }

        int maxCount = -1;

        while (!que.isEmpty()) {

            int[] poll = que.poll();

            maxCount = Math.max(maxCount, poll[2]);


            for (int i = 0; i < 4; i++) {
                int[] dir = DIRS[i];

                int nr = poll[0] + dir[0];
                int nc = poll[1] + dir[1];

                if (nr >= 0 && nc >= 0 && nr < R && nc < C && board[nr][nc] == 0) {
                    // 아직 방문 안 했고, 익지 않은 토마토가 든 곳이라면

                    board[nr][nc] = 1; // 방문했음

                    que.offer(new int[] { nr, nc, poll[2] + 1 });
                }
            }
        }

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (board[i][j] == 0) {
                    System.out.println(-1);
                    return;
                }
            }
        }


        System.out.println(maxCount);


    }
}