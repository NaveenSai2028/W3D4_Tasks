import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class W3D4T4C_A {

    // 9. Second Largest Element
    public static int secondLargest(int[] arr) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }
        return secondLargest;
    }

    // 10. Second Smallest Element
    public static int secondSmallest(int[] arr) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int num : arr) {
            if (num < smallest) {
                secondSmallest = smallest;
                smallest = num;
            } else if (num < secondSmallest && num != smallest) {
                secondSmallest = num;
            }
        }
        return secondSmallest;
    }

    // 11. Left Rotate Array by One
    public static void leftRotateByOne(int[] arr) {
        if (arr.length <= 1) return;
        int first = arr[0];
        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = first;
    }

    // 12. Right Rotate Array by One
    public static void rightRotateByOne(int[] arr) {
        if (arr.length <= 1) return;
        int last = arr[arr.length - 1];
        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = last;
    }

    // 13. Rotate Array by K Positions
    public static void leftRotateByK(int[] arr, int k) {
        int n = arr.length;
        if (n <= 1) return;
        k = k % n;
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);
    }

    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    // 14. Move Zeros to End
    public static void moveZerosToEnd(int[] arr) {
        int nonZeroIndex = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[nonZeroIndex];
                arr[nonZeroIndex] = arr[i];
                arr[i] = temp;
                nonZeroIndex++;
            }
        }
    }

    // 15. Remove Duplicates
    public static void printUniqueElements(int[] arr) {
        Set<Integer> unique = new LinkedHashSet<>();
        for (int num : arr) {
            unique.add(num);
        }
        for (int num : unique) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // 16. Frequency of Each Element
    public static void printFrequency(int[] arr) {
        Map<Integer, Integer> freqMap = new LinkedHashMap<>();
        for (int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        int[] arr1 = {12, 35, 1, 10, 34, 1};
        System.out.println("9. Second Largest: " + secondLargest(arr1));
        System.out.println("10. Second Smallest: " + secondSmallest(arr1));

        int[] arr2 = {1, 2, 3, 4, 5};
        leftRotateByOne(arr2);
        System.out.println("11. Left Rotate by One: " + Arrays.toString(arr2));

        rightRotateByOne(arr2);
        System.out.println("12. Right Rotate by One: " + Arrays.toString(arr2));

        leftRotateByK(arr2, 2);
        System.out.println("13. Left Rotate by 2: " + Arrays.toString(arr2));

        int[] arr3 = {0, 1, 0, 3, 12};
        moveZerosToEnd(arr3);
        System.out.println("14. Move Zeros to End: " + Arrays.toString(arr3));

        int[] arr4 = {4, 2, 4, 5, 2, 3, 1};
        System.out.print("15. Remove Duplicates: ");
        printUniqueElements(arr4);

        System.out.println("16. Frequency of Each Element:");
        printFrequency(arr4);
    }
}
