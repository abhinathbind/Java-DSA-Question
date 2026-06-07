// Q22. Find the second largest element in an array.

public class Q22_SecondLargest {
    public static void main(String[] args) {
        int arr[] = {10, 20, 50, 40, 30};
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int num : arr) {
            if (num > largest) {
                second = largest;
                largest = num;
            } else if (num > second && num != largest) {
                second = num;
            }
        }
        System.out.println(second);
    }
}
