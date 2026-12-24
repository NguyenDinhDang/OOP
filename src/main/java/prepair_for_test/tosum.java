package prepair_for_test;

public class tosum {
    public void swap (int arr[], int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    public void selectionSort(int[] arr, int n) {
        for (int i = 0; i < n - 1; i++) {
        int minIdx = i;
        for (int j = i + 1; j < n; j++) {
            if (arr[j] < arr[minIdx]) {
            minIdx = j;
            }
        }
            if (minIdx != i) {
                swap(arr, i, minIdx);
            }
        }
    }

    public void two_sum (int arr[], int n, int k ) {
        selectionSort(arr, n);

        for(int i =0; i<n; i++) {
            for (int j = i + 1; j<n; j ++) {
                int result = arr[i] + arr[j];
                if (result == k) {
                    System.out.println(arr[i] + " " + arr[j]);
                }
            }
        }
    }
}