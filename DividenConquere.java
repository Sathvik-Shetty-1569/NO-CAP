public class DividenConquere {

    public static void main(String args[]) {
        int arr[] = { 6, 3, 9, 5, 2, 8 };

        quicksort(0,arr.length-1, arr);
        // mergesort(0, arr.length - 1, arr);
        printarr(arr);

    }

    public static void quicksort(int si, int ei, int arr []){
        if(si>=ei){
            return;
        }

        int pivot = partition(si, ei,arr);
        quicksort(si, pivot-1, arr);
        quicksort(pivot+1, ei, arr);
    }

    public static int partition(int si, int ei, int arr[]){
        int i = si-1;
        int pivot = arr[ei];
        for(int j = si;j<=ei;j++){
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
