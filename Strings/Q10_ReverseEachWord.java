// Q10. Reverse each word in a sentence.

public class Q10_ReverseEachWord {
    public static void main(String[] args) {
        String sentence = "my name is abhinath";
        String[] words = sentence.split(" ");
        for (String word : words) {
            String rev = "";
            for (int i = word.length() - 1; i >= 0; i--) {
                rev = rev + word.charAt(i);
            }
            System.out.print(rev + " ");
        }
    }
}
