// Q27. Find the intersection of two arrays.

import java.util.*;

public class Q27_IntersectionOfArrays {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 4};
        int b[] = {3, 4, 5, 6};
        HashSet<Integer> set = new HashSet<>();
        for (int num : a) {
            set.add(num);
        }
        for (int num : b) {
            if (set.contains(num)) {
                System.out.print(num + " ");
            }
        }
    }
}
