import java.util.*;

public class MajorityElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) nums[i] = sc.nextInt();

        int c1 = 0, c2 = 0, e1 = 0, e2 = 0;

        for (int num : nums) {
            if (num == e1) c1++;
            else if (num == e2) c2++;
            else if (c1 == 0) { e1 = num; c1 = 1; }
            else if (c2 == 0) { e2 = num; c2 = 1; }
            else { c1--; c2--; }
        }

        c1 = c2 = 0;
        for (int num : nums) {
            if (num == e1) c1++;
            else if (num == e2) c2++;
        }

        if (c1 > n / 3) System.out.print(e1 + " ");
        if (c2 > n / 3) System.out.print(e2);
    }
}