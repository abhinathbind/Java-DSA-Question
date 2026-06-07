// Q13. Check whether a string contains only digits.

public class Q13_OnlyDigitsCheck {
    public static void main(String[] args) {
        String str = "1234";
        boolean flag = true;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch < '0' || ch > '9') {
                flag = false;
                break;
            }
        }
        System.out.println(flag);
    }
}
