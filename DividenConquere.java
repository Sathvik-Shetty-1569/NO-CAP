public class DividenConquere {

    public static void main(String args[]) {
        int arr[] = { 6, 3, 9, 5, 2, 8 };
        int arr1[] = {4,5,6,8,0,1,2};
        int key = 0;
        String arr2[] = {"sun", "earth", "mars", "mercury"};
        // quicksort(0,arr.length-1, arr);
        // mergesort(0, arr.length - 1, arr);
        // System.out.print(roatatedarray(arr1, key));
        stringmergesort(0,arr2.length-1,arr2);
        printstringarr(arr2);
        // printarr(arr);

    }
    public static void printstringarr(String arr[]){
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void stringmergesort(int si, int ei, String arr[]){
        if(si>=ei){
            return;
        }
        int mid = si + (ei-si)/2;
        stringmergesort(si, mid, arr);
        stringmergesort(mid+1, ei, arr);
        stringmerge(si, mid, ei,arr);
    }

    public static void stringmerge(int si, int mid, int ei,String arr[]){
        String temp [] = new String [ei-si+1];

        int i = si;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= ei) {

            if (isAlphabeticallySmaller(arr[i], arr[j])) {
                temp[k] = arr[i];
                i++;

            } else {
                temp[k] = arr[j];
                j++;
            }

            k++;
        }
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= ei) {
            temp[k++] = arr[j++];
        }

        for (i = si, k = 0; k< temp.length; i++, k++) {
            arr[i] = temp[k];
        }
        
    }

    public static boolean isAlphabeticallySmaller(String str1, String str2){
        if(str1.compareTo(str2) < 0){
            return true;
        }
        else{
            return false;
        }
    }

    public static void quicksort(int si, int ei, int arr []){
        if(si>=ei){
            return;
        }

        int pivot = partition(si, ei,arr);
        quicksort(si, pivot-1, arr);
        quicksort(pivot+1, ei, arr);
    }

    public static int roatatedarray(int nums[], int target) {

        int si = 0;
        int ei = nums.length - 1;
        while (si <= ei) {
            int mid = (si + ei) / 2;
            if (nums[mid] == target) {
                return mid;
            }

            if (nums[si] <= nums[mid]) {// On Line L1
                if (target >= nums[si] && target < nums[mid]) {
                    ei = mid - 1;
                } else {
                    si = mid + 1;
                }
            } else {
                if (target > nums[mid] && target <= nums[ei]) {
                    si = mid + 1;
                } else {
                    ei = mid - 1;
                }
            }
        }
        return -1;

    }

    public static int partition(int si, int ei, int arr[]){
        int i = si-1;
        int pivot = arr[ei];
        for(int j = si;j<ei;j++){
          if(arr[j]<pivot){
            i++;
            int temp = arr[j];
            arr[j] = arr[i];
            arr[i] = temp;
          }  
        }

        i++;
        int temp = arr[i];
        arr[i] = pivot;
        arr[ei] = temp;

        return i;
    }

    public static void mergesort(int si, int ei, int arr[]) {

        if (si >= ei) {
            return;
        }
        int mid = si + (ei - si) / 2;
        mergesort(si, mid, arr);
        mergesort(mid + 1, ei, arr);
        merge(si, mid, ei, arr);
    }

    public static void merge(int si, int mid, int ei, int arr[]) {

        int temp[] = new int[ei - si + 1];
        int i = si;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= ei) {

            if (arr[i] < arr[j]) {
                temp[k] = arr[i];
                i++;

            } else {
                temp[k] = arr[j];
                j++;
            }

            k++;
        }
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= ei) {
            temp[k++] = arr[j++];
        }

        for (i = si, k = 0; k< temp.length; i++, k++) {
            arr[i] = temp[k];
        }

    }

    public static void printarr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
