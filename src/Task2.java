import java.util.*;

class KthLargest {
    PriorityQueue<Integer> pq;
    int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        pq = new PriorityQueue<>();
        for (int n : nums) add(n);
    }

    public int add(int val) {
        pq.add(val);
        if (pq.size() > k) pq.poll();
        return pq.peek();
    }
}

public class Task2 {
    public static void main(String[] args) {
        KthLargest obj = new KthLargest(3, new int[]{4,5,8,2});

        System.out.println(obj.add(3));  // 4
        System.out.println(obj.add(5));  // 5
        System.out.println(obj.add(10)); // 5
        System.out.println(obj.add(9));  // 8
        System.out.println(obj.add(4));  // 8
    }
}