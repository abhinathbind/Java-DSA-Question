// Q14. Find all duplicate characters in a string.

import java.util.*;

public class Q14_FindAllDuplicateChars {
    public static void main(String[] args) {
        String str = "abhinath";
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (char ch : map.keySet()) {
            if (map.get(ch) > 1) {
                System.out.println(ch);
            }
        }
    }
}
