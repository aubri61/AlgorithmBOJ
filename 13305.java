import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        
        long[] cities = new long[N];
        long[] dist = new long[N - 1];
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        for (int i = 0; i < N - 1; i++) {
            dist[i] = Long.parseLong(st.nextToken());
        }
        
        st = new StringTokenizer(br.readLine());
        
        for (int i = 0; i < N; i++) {
            cities[i] = Long.parseLong(st.nextToken());
        }
        
        long minOil = cities[0];
        long sum = 0;
        
        for (int i = 0; i < N - 1; i++) {
            
            minOil = Math.min(minOil, cities[i]);
            
            sum += minOil * dist[i];
        }
        
        System.out.println(sum);
        
    }
}