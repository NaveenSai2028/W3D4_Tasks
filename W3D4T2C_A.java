import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class W3D4T2C_A {

    // 17. Subarray Sum Equals K
    public static int subarraySumEqualsK(int[] arr, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);
        int currentSum = 0;
        int count = 0;

        for (int num : arr) {
            currentSum += num;
            if (prefixCount.containsKey(currentSum - k)) {
                count += prefixCount.get(currentSum - k);
            }
            prefixCount.put(currentSum, prefixCount.getOrDefault(currentSum, 0) + 1);
        }
        return count;
    }

    // 18. Zero Sum Subarray
    public static boolean hasZeroSumSubarray(int[] arr) {
        Set<Integer> seenSums = new HashSet<>();
        int currentSum = 0;

        for (int num : arr) {
            currentSum += num;
            if (currentSum == 0 || seenSums.contains(currentSum)) {
                return true;
            }
            seenSums.add(currentSum);
        }
        return false;
    }

    // 19. Longest Subarray with Sum K
    public static int longestSubarraySumK(int[] arr, int k) {
        Map<Integer, Integer> firstIndex = new HashMap<>();
        int currentSum = 0;
        int maxLen = 0;

        for (int i = 0; i < arr.length; i++) {
            currentSum += arr[i];
            if (currentSum == k) {
                maxLen = i + 1;
            }
            if (firstIndex.containsKey(currentSum - k)) {
                maxLen = Math.max(maxLen, i - firstIndex.get(currentSum - k));
            }
            firstIndex.putIfAbsent(currentSum, i);
        }
        return maxLen;
    }

    // 20. Count Zero Sum Subarrays
    public static int countZeroSumSubarrays(int[] arr) {
        return subarraySumEqualsK(arr, 0);
    }

    // 21. Equal Number of Zeros and Ones
    public static int longestEqualZerosAndOnes(int[] arr) {
        Map<Integer, Integer> firstIndex = new HashMap<>();
        int currentSum = 0;
        int maxLen = 0;

        for (int i = 0; i < arr.length; i++) {
            currentSum += (arr[i] == 0) ? -1 : 1;
            if (currentSum == 0) {
                maxLen = i + 1;
            }
            if (firstIndex.containsKey(currentSum)) {
                maxLen = Math.max(maxLen, i - firstIndex.get(currentSum));
            } else {
                firstIndex.put(currentSum, i);
            }
        }
        return maxLen;
    }

    // 22. Count Subarrays with Equal Sum
    public static int countSubarraysWithTargetSum(int[] arr, int target) {
        return subarraySumEqualsK(arr, target);
    }

    // 23. Subarray Sum Divisible by K
    public static int subarraysDivisibleByK(int[] arr, int k) {
        Map<Integer, Integer> remainderCount = new HashMap<>();
        remainderCount.put(0, 1);
        int currentSum = 0;
        int count = 0;

        for (int num : arr) {
            currentSum += num;
            int rem = ((currentSum % k) + k) % k;
            if (remainderCount.containsKey(rem)) {
                count += remainderCount.get(rem);
            }
            remainderCount.put(rem, remainderCount.getOrDefault(rem, 0) + 1);
        }
        return count;
    }

    // 24. Longest Subarray with Equal Zeros and Ones
    public static int maxLenEqualZerosAndOnes(int[] arr) {
        return longestEqualZerosAndOnes(arr);
    }

    // 25. Count Subarrays with Given XOR
    public static int countSubarraysWithXorK(int[] arr, int k) {
        Map<Integer, Integer> xorCount = new HashMap<>();
        xorCount.put(0, 1);
        int currentXor = 0;
        int count = 0;

        for (int num : arr) {
            currentXor ^= num;
            int requiredXor = currentXor ^ k;
            if (xorCount.containsKey(requiredXor)) {
                count += xorCount.get(requiredXor);
            }
            xorCount.put(currentXor, xorCount.getOrDefault(currentXor, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, -2, 5};
        System.out.println("17. Subarray Sum Equals 3: " + subarraySumEqualsK(arr1, 3));

        int[] arr2 = {4, 2, -3, 1, 6};
        System.out.println("18. Has Zero Sum Subarray: " + hasZeroSumSubarray(arr2));

        int[] arr3 = {10, 5, 2, 7, 1, 9};
        System.out.println("19. Longest Subarray Sum 15: " + longestSubarraySumK(arr3, 15));

        int[] arr4 = {0, 0, 5, 5, 0, 0};
        System.out.println("20. Count Zero Sum Subarrays: " + countZeroSumSubarrays(arr4));

        int[] binArr = {0, 1, 0, 1, 1, 0, 0};
        System.out.println("21. Equal Zeros and Ones: " + longestEqualZerosAndOnes(binArr));

        System.out.println("22. Count Subarrays Equal Target 3: " + countSubarraysWithTargetSum(arr1, 3));

        int[] arr5 = {4, 5, 0, -2, -3, 1};
        System.out.println("23. Subarray Sum Divisible by 5: " + subarraysDivisibleByK(arr5, 5));

        System.out.println("24. Longest Equal Zeros and Ones: " + maxLenEqualZerosAndOnes(binArr));

        int[] arr6 = {4, 2, 2, 6, 4};
        System.out.println("25. Count Subarrays XOR 6: " + countSubarraysWithXorK(arr6, 6));
    }
}
