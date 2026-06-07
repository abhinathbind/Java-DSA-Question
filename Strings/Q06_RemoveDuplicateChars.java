// Q6. Remove duplicate characters from a string.

import java.util.*;

public class Q06_RemoveDuplicateChars {
    public static void main(String[] args) {
        String str = "program";
        HashSet<Character> set = new HashSet<>();
        String ans = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (!set.contains(ch)) {
                ans = ans + ch;
                set.add(ch);
            }
        }
        System.out.print(ans);
    }
}
