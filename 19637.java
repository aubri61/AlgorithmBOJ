import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        
        int[] cutInt = new int[N];
        String[] cutStr = new String[N];
        
        
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            
            String str = st.nextToken();
            int cut = Integer.parseInt(st.nextToken());
            
            cutStr[i] = str;
            cutInt[i] = cut;
            
        }
        
        
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < M; i++) {
            long score = Long.parseLong(br.readLine());
            
            
            int left = 0;
            int right = N - 1;
            int mid = left;
            
            int minIdx = N;
            
            while (left <= right) {
                mid = (left + right) / 2;
                
                int cur = cutInt[mid];
                
                if (score <= cur) {
                    minIdx = Math.min(minIdx, mid);
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            
            sb.append(cutStr[minIdx] + "\n");
            
        }
        
        System.out.println(sb);
        
        
    }
}