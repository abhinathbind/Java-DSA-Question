// Q15. Find the longest substring without repeating characters.

import java.util.*;

public class Q15_LongestSubstringNoRepeat {
    public static void main(String[] args) {
        String str = "abcabcab";
        HashSet<Character> set = new HashSet<>();
        int left = 0, max = 0;
        for (int right = 0; right < str.length(); right++) {
            while (set.contains(str.charAt(right))) {
                set.remove(str.charAt(left));
                left++;
            }
            set.add(str.charAt(right));
            max = Math.max(max, right - left + 1);
        }
        System.out.println(max);
    }
}
