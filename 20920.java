import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        
        Map<String, Integer> map = new HashMap<>();
        
        for (int i = 0; i < N; i++) {
            String str = br.readLine();
            
            if (str.length() >= M) {
                
                
                int count = map.getOrDefault(str, 0);
                map.put(str, count + 1);
            }
        }
        
        // System.out.println(map);
        
        
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(map.entrySet());
        
        entries.sort((a, b) -> {
            
            if (b.getValue().equals(a.getValue())) {
                if (b.getKey().length() == a.getKey().length()) {
                    return a.getKey().compareTo(b.getKey());
                }
                
                return Integer.compare(b.getKey().length(), a.getKey().length());
            }
            
            return Integer.compare(b.getValue(), a.getValue());
        });
        
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < entries.size(); i++) {
            sb.append(entries.get(i).getKey() + "\n");
        }
        
        System.out.println(sb);
        
    }
}