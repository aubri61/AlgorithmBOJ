import java.io.*;
import java.util.*;

class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int C = Integer.parseInt(st.nextToken());
        int R = Integer.parseInt(st.nextToken());
        int H = Integer.parseInt(st.nextToken());

        int[][][] board = new int[H][R][C];

        // h, i, j 좌표랑 며칠인지 0 (카운트) 총 4개.
        Queue<int[]> que = new ArrayDeque<>();

        boolean allRotten = true;

        for (int h = 0; h < H; h++) {
            for (int i = 0; i < R; i++) {
                st = new StringTokenizer(br.readLine());

                for (int j = 0; j < C; j++) {
                    int num = Integer.parseInt(st.nextToken());
                    board[h][i][j] = num;

                    if (num == 1) {
                        que.offer(new int[] { h, i, j, 0 });

                    }

                    if (num == 0) {
                        allRotten = false;
                    }
                }

            }
        }

        if (allRotten) {
            System.out.println(0);
            return;
        }

        int days = 0;
        int[][] DIRS = new int[][] { { 1, 0, 0 }, { -1, 0, 0 }, { 0, 1, 0 }, { 0, -1, 0 }, { 0, 0, 1 }, { 0, 0, -1 } };


        while (!que.isEmpty()) {
            int[] poll = que.poll();

            int count = poll[3];
            days = Math.max(days, count);

            for (int i = 0; i < 6; i++) {
                int[] dir = DIRS[i];

                int nh = poll[0] + dir[0];
                int nr = poll[1] + dir[1];
                int nc = poll[2] + dir[2];

                if (nh >= 0 && nr >= 0 && nc >= 0 && nh < H && nr < R && nc < C && board[nh][nr][nc] == 0) {
                    board[nh][nr][nc] = 1;
                    que.offer(new int[] { nh, nr, nc, count + 1 });
                }
            }
        }

        for (int h = 0; h < H; h++) {
            for (int i = 0; i < R; i++) {
                for (int j = 0; j < C; j++) {
                    if (board[h][i][j] == 0) {
                        System.out.println(-1);
                        return;
                    }
                }
            }
        }

        System.out.println(days);


    }
}