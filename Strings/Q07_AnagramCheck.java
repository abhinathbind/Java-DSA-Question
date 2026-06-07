// Q7. Check whether two strings are anagrams.

import java.util.*;

public class Q07_AnagramCheck {
    public static void main(String[] args) {
        String S1 = "list";
        String S2 = "stil";
        char[] A1 = S1.toCharArray();
        char[] A2 = S2.toCharArray();
        Arrays.sort(A1);
        Arrays.sort(A2);
        if (Arrays.equals(A1, A2)) {
            System.out.println("anagram");
        } else {
            System.out.println("not anagram");
        }
    }
}
