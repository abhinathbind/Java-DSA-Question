// Q35. Find the number of occurrences of a target element using Binary Search.

public class Q35_CountOccurrencesBinarySearch {
    static int firstOccurrence(int[] arr, int target) {
        int left = 0, right = arr.length - 1, answer = -1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == target) { answer = mid; right = mid - 1; }
            else if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return answer;
    }
    static int lastOccurrence(int[] arr, int target) {
        int left = 0, right = arr.length - 1, answer = -1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == target) { answer = mid; left = mid + 1; }
            else if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return answer;
    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 2, 2, 3, 4};
        int target = 2;
        int first = firstOccurrence(arr, target);
        int last = lastOccurrence(arr, target);
        if (first == -1) System.out.println(0);
        else System.out.println(last - first + 1);
    }
}
