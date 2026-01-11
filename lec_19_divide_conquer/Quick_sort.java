// Average Time Complexity = O(n log n)
// Worst Case Time Complexity = O(n^2)
// Space Complexity = O(1) (ignoring recursion stack)



// worst case occurs when pivot is always the smaller or the largest element in the array
//time complexcitiy=O(nlogn)

public class Quick_sort {

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void quickSort(int arr[], int si, int ei) {

        // Base case
        if (si >= ei) {
            return;
        }

        // Partition
        int pidx = partition(arr, si, ei);

        // Left part
        quickSort(arr, si, pidx - 1);

        // Right part
        quickSort(arr, pidx + 1, ei);
    }

    public static int partition(int arr[], int si, int ei) {

        int pivot = arr[ei];
        int i = si - 1;

        for (int j = si; j < ei; j++) {
            if (arr[j] <= pivot) {
                i++;
                // swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Place pivot at correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[ei];
        arr[ei] = temp;

        return i + 1; // correct pivot index
    }

    public static void main(String args[]) {
        int arr[] = {6, 3, 9, 5, 2, 8};
        quickSort(arr, 0, arr.length - 1);
        printArr(arr);
    }
}
