// Q9. Find the longest word in a sentence.

public class Q09_LongestWord {
    public static void main(String[] args) {
        String sentence = "my name is Abhinath";
        String[] words = sentence.split(" ");
        String longest = "";
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        System.out.println(longest);
    }
}
