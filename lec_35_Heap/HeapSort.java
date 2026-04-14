public class HeapSort {

  public static void heapify(int arr[], int n, int i) {
    int maxIdx = i;
    int left = 2 * i + 1;
    int right = 2 * i + 2;

    if (left < n && arr[left] > arr[maxIdx]) {
      maxIdx = left;
    }

    if (right < n && arr[right] > arr[maxIdx]) {
      maxIdx = right;
    }

    if (maxIdx != i) {
      int temp = arr[i];
      arr[i] = arr[maxIdx];
      arr[maxIdx] = temp;

      heapify(arr, n, maxIdx);
    }
  }

  public static void heapSort(int arr[]) {
    int n = arr.length;

    // Step 1: Build Max Heap
    for (int i = n / 2 - 1; i >= 0; i--) {
      heapify(arr, n, i);
    }

    // Step 2: Push max to end
    for (int i = n - 1; i > 0; i--) {
      int temp = arr[0];
      arr[0] = arr[i];
      arr[i] = temp;

      heapify(arr, i, 0);
    }
  }

  public static void main(String args[]) {
    int arr[] = {5, 4, 1, 3, 2};

    heapSort(arr);

    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i] + " ");
    }
  }
}