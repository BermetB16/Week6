package interface1.exercise11;

public class Exercise11Main {
    public static void main(String[] args) {
        int[] arr1 = {64, 34, 25, 12, 22, 11, 90};
        int[] arr2 = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("Original array: " + arrayToString(arr1));

        Sortable quickSort = new QuickSort();
        quickSort.sort(arr1);
        System.out.println("QuickSort result: " + arrayToString(arr1));

        Sortable mergeSort = new MergeSort();
        mergeSort.sort(arr2);
        System.out.println("MergeSort result: " + arrayToString(arr2));
    }
    public static String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
