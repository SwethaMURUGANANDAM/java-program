class Solution {
    public static int peakElement(int[] arr) {
        for (int i = 1; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1] && arr[i] > arr[i - 1]) {
                return i; // Return the index of the peak element
            }
        }
        return -1; // Return -1 if no peak is found
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 7, 8, 3};
        System.out.println(peakElement(arr)); // Output: 5
    }
}

