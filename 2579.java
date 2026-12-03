import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        
        int[] stairs = new int[N + 1];
        
        for (int i = 1; i <= N; i++) {
            stairs[i] = Integer.parseInt(br.readLine());
        }
        
        int[] dpConsecutive = new int[N + 1];
        int[] dpSkipped = new int[N + 1];
        
        
        dpConsecutive[1] = stairs[1];
        dpSkipped[1] = stairs[1];
        
        for (int i = 2; i <= N; i++) {
            int cur = stairs[i];
            
            dpConsecutive[i] = cur + dpSkipped[i - 1];
            dpSkipped[i] = cur + Math.max(dpSkipped[i - 2], dpConsecutive[i - 2]);
        }
        
        
        System.out.println(Math.max(dpConsecutive[N], dpSkipped[N]));
        
        
    }
}