import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        
        int count = 0;
        
        // 첫번째 단어 먼저 처리.
        
        String first = br.readLine();
        int len = first.length();
        
        int[] firstArr = new int[26];
        
        
        for (int i = 0; i < len; i++) {
            char cur = first.charAt(i);
            
            firstArr[cur - 'A']++;
        }
        
        
        for (int i = 0; i < N - 1; i++) {
            String s = br.readLine();
            
            if (Math.abs(s.length() - len) > 1) {
                continue;
            }
            
            int[] clone = firstArr.clone();
            
            
            for (int j = 0; j < s.length(); j++) {
                char cur = s.charAt(j);
                
                clone[cur - 'A']--;
            }
            
            int diffCount = 0;
            
            for (int a : clone) {
                diffCount += Math.abs(a);
            }
            
            if (diffCount <= 2) {
                count++;
            }
            
            
            
        }
        
        System.out.println(count);
        
    }
}