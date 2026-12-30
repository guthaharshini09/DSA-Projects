import java.util.Arrays;

// CO3: Two pointers, sliding window, prefix sums
public class CO3Patterns {
    // Two pointers on a sorted array: O(n)
    static int[] twoFares(int[] s, int budget) {
        int left = 0, right = s.length - 1;
        while (left < right) {
            int total = s[left] + s[right];
            if (total == budget) return new int[]{s[left], s[right]};
            if (total < budget) left++;
            else right--;
        }
        return null;
    }

    // Sliding window: cheapest k back-to-back slots, O(n)
    static int[] cheapestWindow(int[] f, int k) {
        if (k <= 0 || k > f.length) throw new IllegalArgumentException("invalid k");
        int window = 0;
        for (int i = 0; i < k; i++) window += f[i];
        int best = window, start = 0;
        for (int i = k; i < f.length; i++) {
            window += f[i] - f[i - k];          // add new, drop old
            if (window < best) {
                best = window;
                start = i - k + 1;
            }
        }
        return new int[]{start, best};
    }

    // Prefix sums: O(n) to build, O(1) per query
    static int[] buildPrefix(int[] f) {
        int[] p = new int[f.length + 1];
        for (int i = 0; i < f.length; i++) p[i + 1] = p[i] + f[i];
        return p;
    }

    static double average(int[] p, int i, int j) {
        return (double) (p[j + 1] - p[i]) / (j - i + 1);
    }

    public static void main(String[] args) {
        int[] fares = {120, 150, 210, 240, 130, 110, 270, 160};
        int[] sorted = fares.clone();
        Arrays.sort(sorted);
        System.out.println("Two fares for 360: " + Arrays.toString(twoFares(sorted, 360)));
        int[] w = cheapestWindow(fares, 3);
        System.out.println("Cheapest 3 slots start at index " + w[0] + ", total " + w[1]);
        System.out.println("Average of slots 1 to 3: " + average(buildPrefix(fares), 1, 3));
    }
}
