import java.util.Arrays;

public class ArraysUtils {

    public static int sum(int[] arr) {
        int sum = 0;
        for (int a : arr) {
            sum += a;
        }
        return sum;
    }

    public static double average(int[] arr) {
        double sum = 0;
        for (int a : arr) {
            sum += a;
        }
        return sum / arr.length;
    }

    public static int max(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }
        return max;
    }

    public static int min(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (min > arr[i]) {
                min = arr[i];
            }
        }
        return min;
    }

    public static int countEven(int[] arr) {
        int even = 0;
        for (int a : arr) {
            if (a % 2 == 0) {
                even += 1;
            }
        }
        return even;
    }

    public static void reverse(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            int a = arr[i];
            int b = arr[(arr.length - 1 - i)];
            arr[i] = b;
            arr[arr.length - 1 - i] = a;
        }
    }

    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (mid < target) {
                left = mid + 1;
            }else if(mid > target){
                right = mid - 1;
            } else{
                return mid;
            }
        }
        return -1;
    }

}

