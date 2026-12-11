import java.io.*;
import java.util.*;

class Main {
    
    // 다른 방식으로
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int R = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());
        
        int[][] arr = new int[R][C];
        
        // 방향별 최소값
        int[][][] dp = new int[R][C][3];
        
        for (int[][] rows : dp) {
            for (int[] cols : rows) {
                Arrays.fill(cols, Integer.MAX_VALUE);
            }
        }
        
        for (int i = 0; i < R; i++) {
            st = new StringTokenizer(br.readLine());
            
            for (int j = 0; j < C; j++) {
                int num = Integer.parseInt(st.nextToken());
                arr[i][j] = num;
                
                if (i == 0) {
                    // 처음 방향은 아무거나 갈 수 있다
                    Arrays.fill(dp[i][j], num);
                }
            }
        }
        
        
        int[][] DIRS = new int[][] { { 1, 0 }, { 1, -1 }, { 1, 1 } };
        
        
        for (int i = 0; i < R - 1; i++) {
            for (int j = 0; j < C; j++) {
                for (int prev = 0; prev < 3; prev++) {
                    
                    int cur = dp[i][j][prev];
                    
                    if (cur == Integer.MAX_VALUE) {
                        continue;
                    }
                    
                    // 다음 탐색 방향
                    for (int x = 0; x < 3; x++) {
                        if (x == prev) {
                            continue;
                        }
                        
                        int[] dir = DIRS[x];
                        
                        
                        int nr = i + dir[0];
                        int nc = j + dir[1];
                        
                        if (nr >= 0 && nc >= 0 && nr < R && nc < C) {
                            
                            dp[nr][nc][x] = Math.min(dp[nr][nc][x], cur + arr[nr][nc]);
                        }
                        
                    }
                    
                    
                }
            }
        }
        
        
        int min = Integer.MAX_VALUE;
        
        for (int i = 0; i < C; i++) {
            for (int j = 0; j < 3; j++) {
                
                min = Math.min(min, dp[R - 1][i][j]);
            }
        }
        
        
        System.out.println(min);
        
        
        
    }
    
    // bfs
    // public static void main(String[] args) throws IOException {
    // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    // StringTokenizer st = new StringTokenizer(br.readLine());
    
    // int R = Integer.parseInt(st.nextToken());
    // int C = Integer.parseInt(st.nextToken());
    
    // int[][] arr = new int[R][C];
    
    // // 방향별 최소값
    // int[][][] dp = new int[R][C][3];
    
    // Queue<int[]> que = new ArrayDeque<>();
    
    // for (int i = 0; i < R; i++) {
    // st = new StringTokenizer(br.readLine());
    
    // for (int j = 0; j < C; j++) {
    // int num = Integer.parseInt(st.nextToken());
    // arr[i][j] = num;
    
    // if (i == 0) {
    // // 처음 방향은 아무거나 갈 수 있다
    // que.offer(new int[] { i, j, num, -1 });
    
    // dp[0][j][0] = num;
    // dp[0][j][1] = num;
    // dp[0][j][2] = num;
    // }
    // }
    // }
    
    // int[][] DIRS = new int[][] { { 1, 0 }, { 1, -1 }, { 1, 1 } };
    
    // int min = Integer.MAX_VALUE;
    
    // while (!que.isEmpty()) {
    // int[] poll = que.poll();
    
    // int row = poll[0];
    // int col = poll[1];
    // int sum = poll[2];
    // int prevDir = poll[3];
    
    // // 도착
    // if (row == R - 1) {
    // min = Math.min(min, sum);
    // continue;
    // }
    
    // for (int i = 0; i < 3; i++) {
    
    // if (i != prevDir) {
    
    // int[] dir = DIRS[i];
    
    // int nr = row + dir[0];
    // int nc = col + dir[1];
    
    // if (nr >= 0 && nc >= 0 && nr < R && nc < C) {
    // que.offer(new int[] { nr, nc, sum + arr[nr][nc], i });
    // }
    
    
    // }
    // }
    // }
    
    
    
    // System.out.println(min);
    
    
    
    // }
    
    
}