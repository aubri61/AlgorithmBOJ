import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        
        Queue<Integer> que = new ArrayDeque<>();
        
        for (int i = 1; i <= n; i++) {
            que.offer(i);
        }
        
        int count = 0;
        
        while (que.size() > 1) {
            int poll = que.poll();
            
            if (count % 2 == 1) {
                que.offer(poll);
            }
            count++;
        }
        
        System.out.println(que.poll());
    }
}