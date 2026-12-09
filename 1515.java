import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        
        int num = 1;
        int idx = 0;
        
        while (idx < str.length()) {
            String s = String.valueOf(num);
            
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == str.charAt(idx)) {
                    idx++;
                }
                
                // 올리다가 끝나면
                if (idx == str.length()) {
                    System.out.println(num);
                    return;
                }
            }
            
            
            
            num++;
            
        }
        
        
        
        
        
        
    }
}

