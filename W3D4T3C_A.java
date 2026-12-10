import java.util.Arrays;

public class W3D4T3C_A {

    // 1. Array Traversal
    public static void traverseArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // 2. Sum of Array Elements
    public static int sumOfArray(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    // 3. Average of Array Elements
    public static double averageOfArray(int[] arr) {
        if (arr.length == 0) return 0.0;
        int sum = sumOfArray(arr);
        return (double) sum / arr.length;
    }

    // 4. Maximum Element
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // 5. Minimum Element
    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    // 6. Count Even and Odd Elements
    public static void countEvenAndOdd(int[] arr) {
        int evenCount = 0;
        int oddCount = 0;
        for (int num : arr) {
            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        System.out.println("Even: " + evenCount + ", Odd: " + oddCount);
    }

    // 7. Search an Element
    public static boolean searchElement(int[] arr, int target) {
        for (int num : arr) {
            if (num == target) {
                return true;
            }
        }
        return false;
    }

    // 8. Reverse an Array
    public static void reverseArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {12, 5, 8, 21, 4, 17};

        System.out.print("1. Array Traversal: ");
        traverseArray(arr);

        System.out.println("2. Sum of Elements: " + sumOfArray(arr));
        System.out.println("3. Average of Elements: " + averageOfArray(arr));
        System.out.println("4. Maximum Element: " + findMax(arr));
        System.out.println("5. Minimum Element: " + findMin(arr));

        System.out.print("6. Count Even and Odd: ");
        countEvenAndOdd(arr);

        System.out.println("7. Search 21: " + searchElement(arr, 21));

        reverseArray(arr);
        System.out.println("8. Reversed Array: " + Arrays.toString(arr));
    }
}
