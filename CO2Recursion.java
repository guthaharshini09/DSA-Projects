import java.util.Arrays;

// CO2: Recursion (divide and conquer) with a visible call stack
public class CO2Recursion {
    // Time O(n log n), Space O(n)
    static int[] mergeSort(int[] a, String pad) {
        System.out.println(pad + "call   " + Arrays.toString(a));
        int[] result = a;                       // base case: size 0 or 1
        if (a.length > 1) {                     // recursive case
            int mid = a.length / 2;
            int[] left = mergeSort(Arrays.copyOfRange(a, 0, mid), pad + "  ");
            int[] right = mergeSort(Arrays.copyOfRange(a, mid, a.length), pad + "  ");
            result = merge(left, right);
        }
        System.out.println(pad + "return " + Arrays.toString(result));
        return result;
    }

    static int[] merge(int[] l, int[] r) {
        int[] out = new int[l.length + r.length];
        int i = 0, j = 0;
        for (int k = 0; k < out.length; k++) {
            if (j >= r.length || (i < l.length && l[i] <= r[j])) out[k] = l[i++];
            else out[k] = r[j++];
        }
        return out;
    }

    // Time O(log n), Space O(log n) call stack
    static int binarySearch(int[] a, int target, int low, int high) {
        if (low > high) return -1;              // base case: not found
        int mid = low + (high - low) / 2;
        if (a[mid] == target) return mid;       // base case: found
        if (target < a[mid]) return binarySearch(a, target, low, mid - 1);
        return binarySearch(a, target, mid + 1, high);
    }

    public static void main(String[] args) {
        int[] sorted = mergeSort(new int[]{240, 120, 210, 150, 130}, "");
        System.out.println("Sorted fares: " + Arrays.toString(sorted));
        System.out.println("Index of 210: " + binarySearch(sorted, 210, 0, sorted.length - 1));
    }
}