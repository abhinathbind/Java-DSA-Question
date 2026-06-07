// Q33. Find the first occurrence of an element in a sorted array.

public class Q33_FirstOccurrence {
    public static void main(String[] args) {
        int arr[] = {1, 2, 2, 2, 3, 4};
        int target = 2;
        int left = 0, right = arr.length - 1;
        int answer = -1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == target) {
                answer = mid;
                right = mid - 1;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        System.out.println(answer);
    }
}
