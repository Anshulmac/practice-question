import java.util.*;

public class Rainwater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] h = new int[n];

        for (int i = 0; i < n; i++) h[i] = sc.nextInt();

        int l = 0, r = n - 1;
        int leftMax = 0, rightMax = 0, water = 0;

        while (l < r) {
            if (h[l] < h[r]) {
                if (h[l] >= leftMax) leftMax = h[l];
                else water += leftMax - h[l];
                l++;
            } else {
                if (h[r] >= rightMax) rightMax = h[r];
                else water += rightMax - h[r];
                r--;
            }
        }

        System.out.println(water);
    }
}