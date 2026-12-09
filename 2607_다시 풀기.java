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
        
        Map<Character, Integer> firstMap = new HashMap<>();
        Set<Character> firstSet = new HashSet<>();
        
        for (int i = 0; i < len; i++) {
            char cur = first.charAt(i);
            
            firstMap.put(cur, (firstMap.getOrDefault(cur, 0)) + 1);
            firstSet.add(cur);
        }
        
        for (int i = 0; i < N - 1; i++) {
            String s = br.readLine();
            
            if (s.length() - len > 1) {
                continue;
            }
            
            Map<Character, Integer> map = new HashMap<>();
            Set<Character> set = new HashSet<>();
            
            for (int j = 0; j < s.length(); j++) {
                char cur = s.charAt(j);
                
                map.put(cur, (map.getOrDefault(cur, 0)) + 1);
                set.add(cur);
                
            }
            
            // 세가지 경우의 수
            
            if (s.length() == len) {
                int diffCount = 0;
                
                for (char )
            }
            
            
            
        }
        
        
    }
}