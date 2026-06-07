// Q5. Find the first repeated character in a string.

import java.util.*;

public class Q05_FirstRepeatedChar {
    public static void main(String[] args) {
        String str = "program";
        HashSet<Character> set = new HashSet<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (set.contains(ch)) {
                System.out.println(ch);
                break;
            }
            set.add(ch);
        }
    }
}
