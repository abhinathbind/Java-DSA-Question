// Q16. Replace spaces with a specific character.

public class Q16_ReplaceSpaces {
    public static void main(String[] args) {
        String str = "my name is abhinath";
        String ans = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == ' ') {
                ans = ans + '-';
            } else {
                ans = ans + ch;
            }
        }
        System.out.println(ans);
    }
}
