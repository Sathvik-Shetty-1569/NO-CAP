import java.util.Arrays;
import java.util.Scanner;

public class arrays {
    public static void main(String[] args) {
        int arr[] = { 0, 1, 2, -3, 4, -5, 7, 9 };
        int key = 0;
        // binearySearch(arr, key);
        // reverseArray(arr);
        // pairSum(arr);
        // subarray(arr);
        // maxsubarray(arr);
        // kadanesmaxsubarraysum(arr);
        // prefixmaxsubarraysum(arr);
        // System.out.print(roatatedarray(key));
        // System.out.println(distinctint(arr));
        // stockprice();
    }

    public static void stockprice(){

        int arr[] = {7,1,5,3,6,4};
        int buy = Integer.MAX_VALUE;
        int maxprofit = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            if(buy > arr[i]){
                buy = arr[i];
            }else{
                int sp = arr[i] - buy;
                if(maxprofit < sp){
                    maxprofit = sp;
                }
            }
        }
        System.out.println("Maximum Profit is "+maxprofit);
    }


    public static int roatatedarray( int target) {

        int nums[] = {4,  5, 6, 7, 0, 1, 2};
        int l = 0;
        int r = nums.length - 1;

        while (l <= r) {
            int m = (l + r) / 2;
            if (nums[m] == target) {
                return m;
            }
            
            if (nums[l] <= nums[m]) {
                if (target >= nums[l] && target < nums[m]) {
                    r = m - 1;
                } else {
                    l = m + 1;
                }
            } 
            
            else {
                if (target > nums[m] && target <= nums[r]) {
                    l = m + 1;
                } else {
                    r = m - 1;
                }
            }
        }
        return -1;

    }

    public static boolean distinctint(int arr[]) {

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void kadanesmaxsubarraysum(int arr[]) {
        int curr = 0;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {

            if (curr < 0) {
                curr = 0;
            }

            curr = curr + arr[i];
            if (curr > max) {
                max = curr;
            }

        }

        //    int i = 0;
        //  while(i<arr.length){
        //     if(curr<0){
        //         curr = 0;
        //     }
        //     curr = arr[i] + curr;
        //     i++;
        //     if(max<curr){
        //         max = curr;
        //     }
        //  }
        System.out.print("Max Subarray sum is " + max);
    

    }

    public static void prefixmaxsubarraysum(int arr[]) {
        // int arr[] = { 0, 1, 2, -3, 4, -5,7 ,9 };

        int pre[] = new int[arr.length];
        pre[0] = arr[0];
        int cursum ;
        int max = Integer.MIN_VALUE;
        for (int i = 1; i < arr.length; i++) {
            pre[i] = pre[i - 1] + arr[i];
        }
        System.out.println(Arrays.toString(pre));

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = i; j < arr.length; j++) {
                cursum = i == 0 ? pre[j] : pre[j] - pre[i-1];
                System.out.print(cursum+" ");

                if (max < cursum) {
                    max = cursum;
                }
            }
            System.out.println();

        }
        System.out.print("Max Subarray sum is " + max);

    }

    public static void maxsubarray(int arr[]) {
        int max = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    sum = sum + arr[k];
                }
                if (max < sum) {
                    max = sum;
                }
            }
        }
        System.out.println("Max Subarray Sum is " + max);
    }

    public static void pairSum(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                System.out.print("(" + arr[i] + "," + arr[j] + ")");
            }
            System.out.println();
        }
    }

    public static void subarray(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                System.out.print("(");
                for (int k = i; k <= j; k++) {
                    if (k == j) {
                        System.out.print(arr[k]);

                    } else {
                        System.out.print(arr[k] + ",");
                    }
                }
                System.out.print(")" + "\n");

            }
        }
    }

    public static void reverseArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }

    }

    public static void binearySearch() {
        int arr[]= {3,4,7,8,9};
        int key = 7;
        int start = 0;
        int end = arr.length - 1;
        boolean found = false;
        while (start <= end) {
            int mid = start + end / 2;
            if (arr[mid] == key) {
                found = true;
                System.out.println("Element found at index " + mid);
                return;
            }
            if (arr[mid] < key) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        if (!found) {
            System.out.println("Element not found in the array");
        }
    }
}
