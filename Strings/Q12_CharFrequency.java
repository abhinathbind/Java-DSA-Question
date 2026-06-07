// Q12. Find the frequency of a given character in a string.

public class Q12_CharFrequency {
    public static void main(String[] args) {
        String str = "abhinath";
        char target = 'a';
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == target) {
                count++;
            }
        }
        System.out.println(count);
    }
}
