import java.io.*;
import java.util.*;

class Main {
    
    static final int[][] DIRS = new int[][] { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };
    static int[][] board, dist;
    static boolean[][] visited;
    
    static int R, C;
    
    
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        
        
        // bfs.
        
        board = new int[R][C];
        dist = new int[R][C];
        visited = new boolean[R][C];
        
        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }
        
        int[] target = new int[2];
        
        // dp 식으로 해야하나? 내가 여기까지 온 거리랑. dp 값이랑.
        
        for (int i = 0; i < R; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < C; j++) {
                int num = Integer.parseInt(st.nextToken());
                if (num == 2) {
                    target = new int[] { i, j };
                }
                
                if (num == 2 || num == 0) {
                    dist[i][j] = 0;
                }
                
                board[i][j] = num;
            }
        }
        
        // System.out.println(Arrays.deepToString(board));
        
        
        // 0 못가는 땅. 1 가는 땅. 2는 타겟
        
        Queue<int[]> path = new ArrayDeque<>();
        visited[target[0]][target[1]] = true;
        
        path.offer(new int[] { target[0], target[1], 0 });
        
        while (!path.isEmpty()) {
            int[] poll = path.poll();
            
            int r = poll[0];
            int c = poll[1];
            int cur = board[r][c];
            int count = poll[2];
            
            if (cur == 0) {
                dist[r][c] = 0;
                continue;
            } else {
                dist[r][c] = count;
            }
            
            for (int i = 0; i < 4; i++) {
                int[] dir = DIRS[i];
                
                int nr = r + dir[0];
                int nc = c + dir[1];
                
                if (nr >= 0 && nc >= 0 && nr < R && nc < C && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    path.offer(new int[] { nr, nc, count + 1 });
                }
            }
        }
        
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                sb.append(dist[i][j] + " ");
            }
            
            if (i < R - 1) {
                
                sb.append("\n");
            }
        }
        
        System.out.println(sb);
        
    }
    
    
    
}