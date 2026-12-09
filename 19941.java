import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        
        Queue<Integer> burgers = new ArrayDeque<>();
        Queue<Integer> people = new ArrayDeque<>();
        
        String s = br.readLine();
        
        int count = 0;
        
        for (int i = 0; i < N; i++) {
            char cur = s.charAt(i);
            
            boolean match = false;
            switch (cur) {
                case 'H':
                    
                    
                    while (!people.isEmpty()) {
                        int poll = people.poll();
                        
                        if (i - poll <= K) {
                            count++;
                            match = true;
                            break;
                        }
                    }
                    
                    
                    if (!match) {
                        burgers.offer(i);
                    }
                    
                    
                    break;
                case 'P':
                    
                    
                    while (!burgers.isEmpty()) {
                        int poll = burgers.poll();
                        
                        if (i - poll <= K) {
                            count++;
                            match = true;
                            break;
                        }
                    }
                    
                    
                    if (!match) {
                        people.offer(i);
                    }
                    
                    
                    break;
            }
        }
        
        System.out.print(count);
        
        
    }
}