import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int K = Integer.parseInt(br.readLine());
        
        for (int i = 0; i < K; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int idx = Integer.parseInt(st.nextToken());
            
            st = new StringTokenizer(br.readLine());
            Queue<int[]> que = new ArrayDeque<>();
            
            int count = 0;
            
            for (int j = 0; j < N; j++) {
                int num = Integer.parseInt(st.nextToken());
                que.offer(new int[] { j, num });
            }
            
            // System.out.printf("\n\n\n\n@@@@@@지금 %d 번째 보는 중. idx: %d%n", i + 1, idx);
            // System.out.println(Arrays.deepToString(que.toArray()));
            
            while (!que.isEmpty()) {
                int[] peek = que.peek();
                
                // System.out.printf("\n\n\nwhile문 들어옴! peek: %s%n", Arrays.toString(peek));
                
                boolean exist = false;
                
                for (int[] docs : que) {
                    // 더 큰 게 하나라도 있으면
                    if (docs[1] > peek[1]) {
                        
                        exist = true;
                        // System.out.println("큰 거 있어요. 나보다 큰 거.");
                        break;
                    }
                }
                
                
                int[] poll = que.poll();
                // System.out.printf("일단 뽑았음. poll: %s%n", Arrays.toString(poll));
                
                if (exist) {
                    que.offer(poll);
                    // System.out.printf("큰 거 존재해서 다시 집어넣었음. 넣고 나서 큐. %s%n",
                    // Arrays.deepToString(que.toArray()));
                } else {
                    count++;
                    // System.out.printf("큰거 없어서 이제 프린트할 거야. 카운트: %d%n", count);
                    // System.out.printf("뽑고 나서 큐: %s%n", Arrays.deepToString(que.toArray()));
                    
                    if (poll[0] == idx) {
                        // System.out.printf("근데 내가 찾으려는 idx네? 현재 폴의 인덱스: %d, 내가 찾으려는 idx: %d%n",
                        // poll[0], idx);
                        System.out.println(count);
                        break;
                    }
                    
                }
                
                // System.out.println("-----------");
                
            }
            
            
        }
        
    }
}