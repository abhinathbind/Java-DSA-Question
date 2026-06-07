// Q21. Find the largest element in an array.

public class Q21_LargestElement {
    public static void main(String[] args) {
        int arr[] = {10, 5, 25, 8, 17};
        int largest = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }
        System.out.println(largest);
    }
}
