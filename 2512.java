import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        
        int[] arr = new int[N];
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int sum = 0;
        int max = 0;
        int min = Integer.MAX_VALUE;
        
        for (int i = 0; i < N; i++) {
            int num = Integer.parseInt(st.nextToken());
            arr[i] = num;
            sum += num;
            max = Math.max(max, num);
            min = Math.min(min, num);
            
        }
        
        int M = Integer.parseInt(br.readLine());
        
        if (sum <= M) {
            System.out.println(max);
            return;
        }
        
        if (M / N <= min) {
            System.out.println(M / N);
            return;
        }
        
        // min, max를 알고 있어. 일단 min+1, max-1 로하고.
        
        int left = min + 1;
        int right = max - 1;
        int mid = left;
        
        // System.out.printf("들어가기 전에 left: %d, right: %d, mid: %d%n", left, right,
        // mid);
        
        // 리셋
        max = 0;
        
        while (left <= right) {
            mid = (left + right) / 2;
            
            // System.out.printf("\n while 들어왔어요!!!! left: %d, right:%d, mid:%d%n", left,
            // right, mid);
            
            int tempSum = 0;
            
            for (int num : arr) {
                if (num <= mid) {
                    tempSum += num;
                } else {
                    tempSum += mid;
                }
            }
            
            // System.out.printf("여기서 다 더한 값: %d, Max 제한: %d%n", tempSum, M);
            
            if (tempSum == M) {
                max = mid;
                // System.out.println("같아요.");
                break;
            } else if (tempSum < M) {
                
                max = Math.max(max, mid);
                left = mid + 1;
                // System.out.println("더 작아서 오른쪽으로 탐색할게.");
                
            } else {
                right = mid - 1;
                // System.out.println("더 커서 왼쪽으로 탐색할게.");
                
            }
            
            // System.out.println("-------------\n");
            
        }
        
        System.out.println(max);
        
    }
}