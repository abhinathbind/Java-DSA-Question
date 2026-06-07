// Q11. Reverse the order of words in a sentence.

public class Q11_ReverseWordOrder {
    public static void main(String[] args) {
        String str = "my name is abhinath";
        String[] word = str.split(" ");
        for (int i = word.length - 1; i >= 0; i--) {
            System.out.print(word[i] + " ");
        }
    }
}
