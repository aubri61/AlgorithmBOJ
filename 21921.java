import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int X = Integer.parseInt(st.nextToken());
        
        Queue<Integer> que = new ArrayDeque<>();
        
        int max = 0;
        int maxCount = 0;
        int sum = 0;
        
        
        st = new StringTokenizer(br.readLine());
        
        for (int i = 0; i < N; i++) {
            int num = Integer.parseInt(st.nextToken());
            // System.out.printf("%n%n%d번째 숫자: %d. 현재 큐 갯수: %d. 현재 sum:%d, 현재 max:%d%n", i +
            // 1, num, que.size(), sum, max);
            
            if (que.size() < X) {
                que.offer(num);
                sum += num;
                
                // System.out.printf("아직 큐가 여유가 있어서 집어넣음. que 갯수: %d, sum: %d%n", que.size(),
                // sum);
                
                // 넣은 시점에서 확인
                if (que.size() == X) {
                    
                    // System.out.printf("근데 사이즈가 다차서, 맥스 갱신 시도 할거야. 현재 max: %d%n", max);
                    
                    if (max == sum) {
                        maxCount++;
                        // System.out.printf("어라 맥스랑 현재 섬이랑 같음. sum:%d, max: %d, maxCount:%d%n", sum,
                        // max, maxCount);
                    } else if (sum > max) {
                        maxCount = 1;
                        max = sum;
                        // System.out.printf("섬이 더 커서 맥스 갱신. sum: %d, max:%d, maxCount:%d%n", sum, max,
                        // maxCount);
                        
                    }
                    
                }
                
                
            } else {
                // 개수가 같을때.
                int poll = que.poll();
                // System.out.printf("이미 다 차있어서 뺄거야. poll: %d. 빼고 나서 큐 사이즈: %d%n", poll,
                // que.size());
                
                sum -= poll;
                sum += num;
                
                que.offer(num);
                
                if (max == sum) {
                    maxCount++;
                    // System.out.printf("어라 맥스랑 현재 섬이랑 같음. sum:%d, max: %d, maxCount:%d%n", sum,
                    // max, maxCount);
                } else if (sum > max) {
                    maxCount = 1;
                    max = sum;
                    // System.out.printf("섬이 더 커서 맥스 갱신. sum: %d, max:%d, maxCount:%d%n", sum, max,
                    // maxCount);
                    
                }
                
            }
            
        }
        
        if (max == 0) {
            System.out.println("SAD");
        } else {
            
            System.out.println(max);
            System.out.println(maxCount);
        }
        
    }
}