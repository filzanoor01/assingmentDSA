public class RecursionProblems {

    static int factorial(int n) {
        if (n == 0) // base case
            return 1;
        return n * factorial(n - 1); // recursive case
    }

    static int fibonacci(int n) {
        if (n == 0) return 0; // base case
        if (n == 1) return 1; // base case
        return fibonacci(n - 1) + fibonacci(n - 2); // recursive case
    }

    static int sumArray(int[] arr, int n) {
        if (n == 0) return 0; // base case
        return arr[n - 1] + sumArray(arr, n - 1); // recursive case
    }

    static boolean isSorted(int[] arr, int index) {
        if (index == arr.length - 1) return true; // base case
        if (arr[index] > arr[index + 1]) return false;
        return isSorted(arr, index + 1); // recursive case
    }

    static int findMin(int[] arr, int index) {
        if (index == arr.length - 1) return arr[index]; // base case
        int minRest = findMin(arr, index + 1); // recursive case
        return Math.min(arr[index], minRest);
    }

    static int findMax(int[] arr, int index) {
        if (index == arr.length - 1) return arr[index]; // base case
        int maxRest = findMax(arr, index + 1); // recursive case
        return Math.max(arr[index], maxRest);
    }

    public static void main(String[] args) {

        System.out.println("Factorial of 5: " + factorial(5));

        System.out.println("Fibonacci at position 6: " + fibonacci(6));

        int[] arr1 = {2, 4, 6, 8};
        System.out.println("Sum of array: " + sumArray(arr1, arr1.length));

        int[] arr2 = {3, 5, 7, 9};
        System.out.println("Array sorted? " + isSorted(arr2, 0));

        System.out.println("Minimum element: " + findMin(arr2, 0));
        System.out.println("Maximum element: " + findMax(arr2, 0));
    }
}
