class Last_occurance {
    public static void main(String[] args) {

        Last l = new Last();
        int[] arr = {2, 2, 2, 3, 4, 2};

        System.out.println(l.last1(arr, arr.length - 1, 2));
    }
}

class Last {
    int last1(int[] arr, int i, int key) {

        // base condition
        if (i < 0) {
            return -1;
        }

        // check from right side
        if (arr[i] == key) {
            return i;
        }

        // move left
        return last1(arr, i - 1, key);
    }
}
