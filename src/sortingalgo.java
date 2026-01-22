public class sortingalgo {
    static void mergeSort(int[] arr, int left, int right) {
        if (left < right) { // base case: more than 1 element
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid); // recursive case
            mergeSort(arr, mid + 1, right); // recursive case
            merge(arr, left, mid, right); // merge sorted halves
        }
    }

    static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }
    static void quickSort(int[] arr, int low, int high) {
        if (low < high) { // base case
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1); // recursive case
            quickSort(arr, pi + 1, high); // recursive case
        }
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; // pivot element
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
    public static void main(String[] args) {
        int[] arr1 = {5, 1, 4, 2, 8};
        int[] arr2 = arr1.clone(); // for quick sort

        // Merge Sort
        mergeSort(arr1, 0, arr1.length - 1);
        System.out.print("Merge Sorted Array: ");
        for (int n : arr1) System.out.print(n + " ");
        System.out.println();

        // Quick Sort
        quickSort(arr2, 0, arr2.length - 1);
        System.out.print("Quick Sorted Array: ");
        for (int n : arr2) System.out.print(n + " ");
    }

}
