// Q17. Check whether one string is a rotation of another.

public class Q17_RotationCheck {
    public static void main(String[] args) {
        String S1 = "ABCD";
        String S2 = "DCBA";
        String temp = S1 + S2;
        System.out.println(temp.contains(S2));
    }
}
