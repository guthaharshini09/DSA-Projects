// CO1: Time/space complexity, brute force -> efficient
// Problem: biggest fare rise from an earlier time slot to a later one
public class CO1Complexity {
    static long steps;

    // Time O(n^2), Space O(1)
    static int bruteForce(int[] f) {
        int best = 0;
        steps = 0;
        for (int i = 0; i < f.length; i++)
            for (int j = i + 1; j < f.length; j++) {
                steps++;
                best = Math.max(best, f[j] - f[i]);
            }
        return best;
    }

    // Time O(n), Space O(1)
    static int efficient(int[] f) {
        int best = 0, lowest = f[0];
        steps = 0;
        for (int i = 1; i < f.length; i++) {
            steps++;
            best = Math.max(best, f[i] - lowest);
            lowest = Math.min(lowest, f[i]);   // cheapest fare so far
        }
        return best;
    }

    public static void main(String[] args) {
        int[] fares = {120, 150, 210, 240, 130, 110, 270, 160};
        int a = bruteForce(fares);
        System.out.println("Brute force: rise=" + a + ", steps=" + steps);
        int b = efficient(fares);
        System.out.println("Efficient:   rise=" + b + ", steps=" + steps);

        for (int n : new int[]{10, 100, 1000}) {
            int[] data = new int[n];
            for (int i = 0; i < n; i++) data[i] = i;
            bruteForce(data);
            long slow = steps;
            efficient(data);
            System.out.println("n=" + n + ": O(n^2)=" + slow + ", O(n)=" + steps);
        }
    }
}
