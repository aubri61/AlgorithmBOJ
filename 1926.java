import java.io.*;
import java.util.*;

class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int R = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        int[][] board = new int[R][C];

        for (int i = 0; i < R; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < C; j++) {
                int num = Integer.parseInt(st.nextToken());
                board[i][j] = num;
            }
        }

        int paintCount = 0;
        int max = 0;

        Deque<int[]> stack = new ArrayDeque<>();

        final int[][] DIRS = new int[][] { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };


        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {

                if (board[i][j] == 1) {

                    // System.out.printf("현재 좌표: [%d, %d]이고 값은: %d. count는: %d%n", i, j,
                    // board[i][j], paintCount);

                    board[i][j] = -1;
                    stack.push(new int[] { i, j });
                    int width = 1;

                    while (!stack.isEmpty()) {
                        // System.out.printf("while문 돌게요. 처음 stack: %s. 현재 width: %d%n",
                        // Arrays.deepToString(stack.toArray()), width);
                        int[] pop = stack.pop();

                        // System.out.printf("pop한거: %s%n", Arrays.toString(pop));

                        for (int x = 0; x < 4; x++) {
                            int[] dir = DIRS[x];

                            int nr = pop[0] + dir[0];
                            int nc = pop[1] + dir[1];

                            // System.out.printf("nr, nc => [%d, %d]%n", nr, nc);

                            if (nr >= 0 && nc >= 0 && nr < R && nc < C && board[nr][nc] == 1) {
                                // System.out.printf("갈 수 있어서 들어왔어요. 보드 값도 1임. board[nr][nc]: %d%n",
                                // board[nr][nc]);
                                width++;
                                board[nr][nc] = -1;
                                stack.push(new int[] { nr, nc });
                            }

                            // System.out.println("for문 끝------------\n");

                        }

                        // System.out.println("\nwhile문 끝=================\n\n");

                    }

                    max = Math.max(max, width);
                    paintCount++;

                    // System.out.printf("다 돌고 나서 max: %d, paintCount: %d%n%n", max, paintCount);
                }

            }
        }




        System.out.println(paintCount);
        System.out.println(max);


    }


}