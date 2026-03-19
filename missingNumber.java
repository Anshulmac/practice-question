import java.util.*;

public class missingNumber {
    public static void main(String[] args) {
        
        int[] arr = {1,2,3,5,6};
        int n = arr.length + 1;

        int sum = n * (n + 1) / 2;
        int actual = 0;

        for (int num : arr) {
            actual += num;
        }

        System.out.println(sum - actual);
    }
}