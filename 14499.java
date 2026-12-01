import java.io.*;
import java.util.*;

class Main {

    public static final int[][] DIRS = new int[][] { { 0, 1 }, { 0, -1 }, { -1, 0 }, { 1, 0 } };

    // 위, 아래, 좌, 우, 앞, 뒤
    public static final int TOP = 0;
    public static final int BOTTOM = 1;
    public static final int LEFT = 2;
    public static final int RIGHT = 3;
    public static final int FRONT = 4;
    public static final int BACK = 5;

    public static void main(String[] args) throws IOException {
        // 코드 작성

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        // R, C, x, y, K
        int R = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());
        int x = Integer.parseInt(st.nextToken());
        int y = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[][] board = new int[R][C];

        for (int i = 0; i < R; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < C; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // System.out.println(Arrays.deepToString(board));

        st = new StringTokenizer(br.readLine());
        int[] dice = new int[6];

        for (int i = 0; i < K; i++) {
            int dir = Integer.parseInt(st.nextToken());

            int nr = x + DIRS[dir - 1][0];
            int nc = y + DIRS[dir - 1][1];

            // System.out.printf("%d 번째 봅니다. 방향: %d. 좌표: [%d, %d] 에서 -> nr,nc: [%d, %d]%n",
            // i + 1, dir, x, y, nr, nc);

            if (nr < 0 || nc < 0 || nr >= R || nc >= C) {
                // System.out.println("범위 넘어갔음");
                continue;
            }

            int next = board[nr][nc];
            int temp;
            switch (dir) {
                case 1: // 동
                    temp = dice[RIGHT];

                    dice[RIGHT] = dice[BOTTOM];
                    dice[BOTTOM] = dice[LEFT];
                    dice[LEFT] = dice[TOP];
                    dice[TOP] = temp;

                    if (next == 0) {
                        board[nr][nc] = dice[BOTTOM];
                    } else {
                        dice[BOTTOM] = next;
                        board[nr][nc] = 0;
                    }

                    break;
                case 2: // 서
                    temp = dice[LEFT];

                    dice[LEFT] = dice[BOTTOM];
                    dice[BOTTOM] = dice[RIGHT];
                    dice[RIGHT] = dice[TOP];
                    dice[TOP] = temp;

                    if (next == 0) {
                        board[nr][nc] = dice[BOTTOM];
                    } else {
                        dice[BOTTOM] = next;
                        board[nr][nc] = 0;
                    }

                    break;
                case 3: // 북

                    temp = dice[FRONT];

                    dice[FRONT] = dice[TOP];
                    dice[TOP] = dice[BACK];
                    dice[BACK] = dice[BOTTOM];
                    dice[BOTTOM] = temp;

                    if (next == 0) {
                        board[nr][nc] = dice[BOTTOM];
                    } else {
                        dice[BOTTOM] = next;
                        board[nr][nc] = 0;
                    }

                    break;
                case 4: // 남

                    temp = dice[FRONT];

                    dice[FRONT] = dice[BOTTOM];
                    dice[BOTTOM] = dice[BACK];
                    dice[BACK] = dice[TOP];
                    dice[TOP] = temp;

                    if (next == 0) {
                        board[nr][nc] = dice[BOTTOM];
                    } else {
                        dice[BOTTOM] = next;
                        board[nr][nc] = 0;
                    }
                    break;
                default:
                    break;

            }
            System.out.println(dice[TOP]);

            x = nr;
            y = nc;

        }

    }

}