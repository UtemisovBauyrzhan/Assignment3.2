import java.util.*;

public class Task6 {
    public static int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a,b) -> (b[0]*b[0]+b[1]*b[1]) - (a[0]*a[0]+a[1]*a[1])
        );

        for (int[] p : points) {
            pq.add(p);
            if (pq.size() > k)
                pq.poll();
        }

        return pq.toArray(new int[k][]);
    }

    public static void main(String[] args) {
        int[][] points = {{1,3},{-2,2}};
        int[][] res = kClosest(points, 1);

        for (int[] p : res)
            System.out.println(p[0] + "," + p[1]);
    }
}