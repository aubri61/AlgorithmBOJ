import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        PriorityQueue<Integer> smallHeap = new PriorityQueue<>(Comparator.reverseOrder()); // 최대힙
        PriorityQueue<Integer> largeHeap = new PriorityQueue<>();

        for (int i = 0; i < N; i++) {

            int num = Integer.parseInt(br.readLine());

            if (smallHeap.size() == largeHeap.size()) {
                smallHeap.offer(num);
            } else {
                largeHeap.offer(num);
            }

            if (!largeHeap.isEmpty() && smallHeap.peek() > largeHeap.peek()) {
                int small = smallHeap.poll();
                int large = largeHeap.poll();

                largeHeap.offer(small);
                smallHeap.offer(large);
            }

            System.out.println(smallHeap.peek());
        }
    }

    // 시간초과
    // public static void main(String[] args) throws IOException {
    // 코드 작성

    // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    // int N = Integer.parseInt(br.readLine());

    // List<Integer> arr = new ArrayList<>();

    // for (int i = 0; i < N; i++) {

    // int num = Integer.parseInt(br.readLine());

    // int left = 0;
    // int right = arr.size() - 1;
    // int mid = 0;

    // while (left <= right) {
    // mid = (left + right) / 2;

    // if (arr.get(mid) < num) {
    // left = mid + 1;

    // } else {
    // right = mid - 1;

    // }

    // }

    // arr.add(left, num);
    // System.out.println(arr.get((arr.size() - 1) / 2));

    // }

    // }
}