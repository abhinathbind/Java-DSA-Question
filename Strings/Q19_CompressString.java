// Q19. Compress a string.

public class Q19_CompressString {
    public static void main(String[] args) {
        String str = "aabbc";
        String ans = "";
        int count = 1;
        for (int i = 0; i < str.length() - 1; i++) {
            if (str.charAt(i) == str.charAt(i + 1)) {
                count++;
            } else {
                ans = ans + str.charAt(i);
                ans = ans + count;
                count = 1;
            }
        }
        ans = ans + str.charAt(str.length() - 1);
        ans = ans + count;
        System.out.println(ans);
    }
}
