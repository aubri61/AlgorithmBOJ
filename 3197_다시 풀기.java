import java.io.*;
import java.util.*;

class Main {

    public static final int[][] DIRS = new int[][] { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };

    public static char[][] board;
    public static boolean[][] visited;

    public static int[] swan1, swan2;
    public static int minCount = Integer.MAX_VALUE;
    public static int R, C;

    public static void main(String[] args) throws IOException {
        // 코드 작성

        /*
         * 1. 처음 위치에서 최대한 이동하기. 아니면 이동하면서 모든 경로를 저장해두고 X가 가장 적은 것?
         * 특정 스완 위치 1개에서 bfs 를 하면서. 도는데. 거기서 X개수가 가장 적은 걸 보고 고르기?
         * => 근데 이때 이 X들이 다 뚫리는 애들인지도 문제임. 예를 들어 감싸져있다면?
         * => 이때 . 이 하나도 없는 길은 삭제 하기. 중간에 물 잇는 건 ㄱㅊ.
         * 
         * 1. 중간에 물 잇기
         * 2. 중간에 물 없기
         * 3. x로 둘러싸여잇는?
         * 
         * 
         */

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        swan1 = new int[] { -1, -1 };
        swan2 = new int[] { -1, -1 };

        board = new char[R][C];
        visited = new boolean[R][C];

        for (int i = 0; i < R; i++) {
            String line = br.readLine();
            for (int j = 0; j < C; j++) {
                board[i][j] = line.charAt(j);

                if (line.charAt(j) == 'L') {

                    if (swan1[0] == -1 && swan1[1] == -1) {
                        swan1 = new int[] { i, j };
                    } else {
                        swan2 = new int[] { i, j };
                    }

                    board[i][j] = '.';

                }
            }
        }

        int[][] time = new int[R][C];

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (board[i][j] == 'X') {
                    Queue<int[]> que = new ArrayDeque<>();

                    que.offer(new int[] { i, j, 0 });
                    int count = 0;

                    while (!que.isEmpty()) {
                        int[] poll = que.poll();

                        // if (board[poll[0]][poll[1]] == '.') {
                        // count = poll[2] + 1;
                        // break;
                        // }

                        for (int x = 0; x < 4; x++) {
                            int[] dir = DIRS[x];
                            int nr = poll[0] + dir[0];
                            int nc = poll[1] + dir[1];

                            if (nr >= 0 && nc >= 0 && nr < R && nc < C && time[nr][nc] == 0) {
                                if (board[nr][nc] == '.' || time[nr][nc] != 0) {
                                    count = Math.min(poll[2] + 1, time[nr][nc] + 1);
                                    break;
                                } else {
                                    que.offer(new int[] { nr, nc, poll[2] + 1 });
                                }
                            }

                        }
                    }

                    time[i][j] = count;

                }

            }
        }

        System.out.printf("time: %s%n", Arrays.deepToString(time));

        // 좌표 r, c, x 카운트, 물 카운트
        // Deque<int[]> path = new ArrayDeque<>();

        // path.push(new int[] { swan1[0], swan1[1], 0, 0 });
        // visited[swan1[0]][swan1[1]] = true;

        // dfs(path);

        // minCount = (int) Math.ceil((double) minCount / 2);

        // System.out.println(minCount);
        // System.out.printf("최소 카운트: %d%n", minCount);

    }

    public static void dfs(Deque<int[]> path) {

        System.out.printf("\ndfs 왔어요. 현재 path: %s%n", Arrays.deepToString(path.toArray()));

        if (path.isEmpty()) {
            System.out.println("텅 비어서 return;\n");
            return;
        }

        int[] pop = path.pop();

        int waterCount = pop[2];
        int iceCount = pop[3];

        System.out.printf("pop 했어. 현재 코드: [%d, %d], waterCount: %d, iceCount: %d%n", pop[0], pop[1], waterCount,
                iceCount);

        // 도착했을 때
        if (pop[0] == swan2[0] && pop[1] == swan2[1]) {
            System.out.println("도착해부렀음.");
            if (waterCount > 0) {
                minCount = Math.min(iceCount, minCount);
                System.out.println("근데 물이 없어서 못가");
            }

            return;
        }

        if (iceCount > 10 || waterCount > 10) {
            System.out.println("임시방편으로 막을게");
            return;
        }

        for (int i = 0; i < 4; i++) {
            int[] dir = DIRS[i];

            int nr = pop[0] + dir[0];
            int nc = pop[1] + dir[1];

            int nextWater = waterCount;
            int nextIce = iceCount;

            if (nr >= 0 && nc >= 0 && nr < R && nc < C && !visited[nr][nc]) {
                visited[nr][nc] = true;

                if (board[nr][nc] == '.') {
                    nextWater++;
                } else {
                    nextIce++;
                }
                path.push(new int[] { nr, nc, nextWater, nextIce });
                dfs(path);

                visited[nr][nc] = false;
            }
        }
    }
}