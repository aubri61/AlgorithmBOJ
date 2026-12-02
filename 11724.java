import java.io.*;
import java.util.*;

class Main {
    static Deque<Integer> path = new ArrayDeque<>();
    static Map<Integer, List<Integer>> map = new HashMap<>();
    static boolean[] visited;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        
        visited = new boolean[N + 1];
        int count = 0;
        
        
        for (int i = 0; i < M; i++) {
            
            st = new StringTokenizer(br.readLine());
            
            int node1 = Integer.parseInt(st.nextToken());
            int node2 = Integer.parseInt(st.nextToken());
            
            map.computeIfAbsent(node1, k -> new ArrayList<>()).add(node2);
            map.computeIfAbsent(node2, k -> new ArrayList<>()).add(node1);
            
        }
        
        
        
        for (int key = 1; key <= N; key++) {
            if (!visited[key]) {
                visited[key] = true;
                path.push(key);
                dfs();
                count++;
            }
        }
        
        
        System.out.println(count);
        
        
    }
    
    static void dfs() {
        
        while (!path.isEmpty()) {
            int pop = path.pop();
            
            List<Integer> nodes = map.getOrDefault(pop, Collections.emptyList());
            
            for (int v : nodes) {
                if (!visited[v]) {
                    path.push(v);
                    visited[v] = true;
                }
            }
        }
        
        
    }
}