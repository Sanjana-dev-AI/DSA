public class Binary_search {
    public static int binarySearch(int arr[], int si, int ei, int key) {
        // base case
        if (si > ei) {
            return -1;
        }
        int mid = si + (ei - si) / 2;
        // key found
        if (arr[mid] == key) {
            return mid;
        }
        // left part
        if (key < arr[mid]) {
            return binarySearch(arr, si, mid - 1, key);
        } else {
            // right part
            return binarySearch(arr, mid + 1, ei, key);
        }
    }

    public static void main(String args[]) {
        int arr[] = {2, 4, 6, 8, 10, 12, 14};
        int key = 10;
        int result = binarySearch(arr, 0, arr.length - 1, key);
        if (result == -1) {
            System.out.println("Element not found");
        } else {
            System.out.println("Element found at index: " + result);
        }
    }
}