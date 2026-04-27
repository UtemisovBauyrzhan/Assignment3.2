import java.util.*;

public class Task4 {
    public static int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];

        for (char c : tasks)
            count[c - 'A']++;

        Arrays.sort(count);

        int max = count[25] - 1;
        int idle = max * n;

        for (int i = 24; i >= 0 && count[i] > 0; i--) {
            idle -= Math.min(count[i], max);
        }

        return idle > 0 ? idle + tasks.length : tasks.length;
    }

    public static void main(String[] args) {
        char[] tasks = {'A','A','A','B','B','B'};
        int n = 2;

        System.out.println(leastInterval(tasks, n)); // 8
    }
}