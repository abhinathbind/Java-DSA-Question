// Q3. Count the occurrence of each character in a string.

import java.util.*;

public class Q03_CharOccurrenceCount {
    public static void main(String[] args) {
        String str = "Abhinath";
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }
        System.out.println(map);
    }
}
