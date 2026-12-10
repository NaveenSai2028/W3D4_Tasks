import java.util.Arrays;

public class W3D4T1
 {

 //1
    public static int[] createPrefixSum(int[] arr) {
        int n = arr.length;
        int[] prefix = new int[n];
        prefix[0] = arr[0]; 
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
        return prefix; // For {2,4,6,8,10} -> {2, 6, 12, 20, 30}
    }

    // 2. Create Suffix Sum Array
    
    // Flow: Loop backwards from n - 2 down to 0.
    public static int[] createSuffixSum(int[] arr) {
        int n = arr.length;
        int[] suffix = new int[n];
        suffix[n - 1] = arr[n - 1]; 
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + arr[i];
        }
        return suffix; // For {2,4,6,8,10} -> {30, 28, 24, 18, 10}
    }

    // 3. Prefix Sum at Each Index (up to index K, 0-based)
    public static int prefixSumAtIndex(int[] arr, int k) {
        int[] prefix = createPrefixSum(arr); 
        return prefix[k]; 
    }

    // 4. Suffix Sum at Each Index (starting from index K, 0-based)
    public static int suffixSumAtIndex(int[] arr, int k) {
        int[] suffix = createSuffixSum(arr); // Reusing Method 2!
        return suffix[k];
    }

    // 5. Sum of First K Elements (1-based count: e.g., first 3 elements = indices 0, 1, 2)
    public static int sumOfFirstK(int[] arr, int k) {
        if (k <= 0) return 0;
        int[] prefix = createPrefixSum(arr);
        return prefix[k - 1]; 
    }

    // 6. Sum of Last K Elements (1-based count: e.g., last 2 elements = indices 3, 4)
    public static int sumOfLastK(int[] arr, int k) {
        if (k <= 0) return 0;
        int n = arr.length;
        int[] suffix = createSuffixSum(arr);
        return suffix[n - k]; 
    }

    // 7. Range Sum Query from L to R (inclusive, 0-based)
    
    public static int rangeSum(int[] prefix, int L, int R) {
        if (L == 0) {
            return prefix[R];
        }
        return prefix[R] - prefix[L - 1];
    }

    // 8. Update Prefix Sum after changing arr[idx] = newVal
    public static int[] updateAndRebuild(int[] arr, int idx, int newVal) {
        arr[idx] = newVal;              // Step 1: Mutate original array
        return createPrefixSum(arr);    // Step 2: Rebuild prefix array (O(n))
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};

        // Flow: main -> createPrefixSum -> returns array -> prints
        int[] prefix = createPrefixSum(arr);
        System.out.println("1. Prefix Array: " + Arrays.toString(prefix));

        int[] suffix = createSuffixSum(arr);
        System.out.println("2. Suffix Array: " + Arrays.toString(suffix));

        System.out.println("3. Prefix at index 2: " + prefixSumAtIndex(arr, 2)); // 12
        System.out.println("4. Suffix at index 2: " + suffixSumAtIndex(arr, 2)); // 24
        System.out.println("5. Sum of first 3: " + sumOfFirstK(arr, 3));         // 12
        System.out.println("6. Sum of last 2: " + sumOfLastK(arr, 2));           // 18

        // Problem 7: Multiple queries use the SAME precomputed prefix array in O(1) each
        System.out.println("7. Range (1, 3): " + rangeSum(prefix, 1, 3));        // 4+6+8 = 18
        System.out.println("7. Range (0, 4): " + rangeSum(prefix, 0, 4));        // 30

        // Problem 8: Update index 1 from 4 to 10, rebuild, and re-query
        prefix = updateAndRebuild(arr, 1, 10); // arr is now {2, 10, 6, 8, 10}
        System.out.println("8. Updated Range (1, 3): " + rangeSum(prefix, 1, 3)); // 10+6+8 = 24
    }
}