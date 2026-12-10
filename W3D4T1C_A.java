import java.util.Arrays;

public class W3D4T1C_A {

    // 9. Equilibrium Index
    public static int equilibriumIndex(int[] arr) {
        int totalSum = 0;
        for (int num : arr) {
            totalSum += num;
        }

        int leftSum = 0;
        for (int i = 0; i < arr.length; i++) {
            int rightSum = totalSum - leftSum - arr[i];
            if (leftSum == rightSum) {
                return i;
            }
            leftSum += arr[i];
        }
        return -1;
    }

    // 10. Pivot Index
    public static int pivotIndex(int[] arr) {
        return equilibriumIndex(arr);
    }

    // 11. Product of Array Except Self
    public static int[] productExceptSelf(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];

        int leftProduct = 1;
        for (int i = 0; i < n; i++) {
            result[i] = leftProduct;
            leftProduct *= arr[i];
        }

        int rightProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= rightProduct;
            rightProduct *= arr[i];
        }

        return result;
    }

    // 12. Left Sum and Right Sum
    public static void printLeftAndRightSums(int[] arr) {
        int totalSum = 0;
        for (int num : arr) {
            totalSum += num;
        }

        int leftSum = 0;
        for (int i = 0; i < arr.length; i++) {
            int rightSum = totalSum - leftSum - arr[i];
            System.out.println("Index " + i + " -> Left Sum: " + leftSum + ", Right Sum: " + rightSum);
            leftSum += arr[i];
        }
    }

    // 13. Maximum Prefix Sum
    public static int maxPrefixSum(int[] arr) {
        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int num : arr) {
            currentSum += num;
            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }
        return maxSum;
    }

    // 14. Maximum Suffix Sum
    public static int maxSuffixSum(int[] arr) {
        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = arr.length - 1; i >= 0; i--) {
            currentSum += arr[i];
            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }
        return maxSum;
    }

    // 15. Difference Between Prefix and Suffix
    public static int minAbsDiffIndex(int[] arr) {
        int totalSum = 0;
        for (int num : arr) {
            totalSum += num;
        }

        int leftSum = 0;
        int minDiff = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < arr.length; i++) {
            int rightSum = totalSum - leftSum - arr[i];
            int diff = Math.abs(leftSum - rightSum);
            if (diff < minDiff) {
                minDiff = diff;
                minIndex = i;
            }
            leftSum += arr[i];
        }
        return minIndex;
    }

    // 16. Split Array into Two Equal Sum Parts
    public static boolean canSplitEqualSum(int[] arr) {
        int totalSum = 0;
        for (int num : arr) {
            totalSum += num;
        }

        int leftSum = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            leftSum += arr[i];
            int rightSum = totalSum - leftSum;
            if (leftSum == rightSum) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 7, 3, 6, 5, 6};
        System.out.println("9. Equilibrium Index: " + equilibriumIndex(arr1));
        System.out.println("10. Pivot Index: " + pivotIndex(arr1));

        int[] arr2 = {1, 2, 3, 4};
        System.out.println("11. Product Except Self: " + Arrays.toString(productExceptSelf(arr2)));

        System.out.println("12. Left and Right Sums:");
        printLeftAndRightSums(arr2);

        int[] arr3 = {-2, 5, -1, 4, -3};
        System.out.println("13. Max Prefix Sum: " + maxPrefixSum(arr3));
        System.out.println("14. Max Suffix Sum: " + maxSuffixSum(arr3));

        System.out.println("15. Min Diff Index: " + minAbsDiffIndex(arr2));

        int[] arr4 = {1, 2, 3, 6};
        System.out.println("16. Can Split Equal Sum: " + canSplitEqualSum(arr4));
    }
}
