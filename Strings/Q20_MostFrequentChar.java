// Q20. Find the most frequently occurring character in a string.

import java.util.*;

public class Q20_MostFrequentChar {
    public static void main(String[] args) {
        String str = "banana";
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        char answer = ' ';
        int max = 0;
        for (char ch : map.keySet()) {
            if (map.get(ch) > max) {
                max = map.get(ch);
                answer = ch;
            }
        }
        System.out.println(answer);
    }
}
