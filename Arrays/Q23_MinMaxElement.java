// Q23. Find the smallest and largest elements in an array.

public class Q23_MinMaxElement {
    public static void main(String[] args) {
        int arr[] = {10, 2, 50, 8};
        int min = arr[0];
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i];
            if (arr[i] > max) max = arr[i];
        }
        System.out.println("Min = " + min);
        System.out.println("Max = " + max);
    }
}
