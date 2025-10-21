public class Sorting {
 public static void main(String[] args) {
    int arr[] = {5, 2, 8, 1, 3};
    //  bubblesorting(arr);
      //selectionsorting(arr);
    insertion(arr);
    // counting(arr);
    printarr(arr);

 }

public static void counting(int[] arr){

    int max = arr[0];
    for(int i = 1;i<arr.length;i++){
        if(arr[i]> max){
            max = arr[i];
        }
    }

    int count[] = new int[max+1];

    for(int i = 0;i<arr.length;i++){
        count[arr[i]]++;
    }
    int j = 0;
    for(int i = 0;i<count.length;i++){
        while(count[i]>0){
            arr[j] = i;
            count[i]--;
            j++;
        }
    }

}
 public static void insertion(int[] arr ){/*it is sorted and unsorted array */
    //-----------------------shifting method-------------------------
    // for(int i = 1;i<arr.length;i++){
    //     int curr = arr[i];
    //     int prev = i-1;
    //     while(prev >=0 && arr[prev] > curr){
    //         arr[prev+1] = arr[prev];
    //         prev--;
    //     }
    //     arr[prev+1] = arr[curr];
    // }
    for(int i = 0;i<arr.length-1;i++){
        int curr = i;
        int next = arr[i+1];
    boolean count = false;

        while( curr>=0 && next < arr[curr] ){
            arr[curr+1] = arr[curr];
            curr--;
            count = true;
        }
        if(count){
        arr[curr+1] = next;
        }
    }
// -----------------swapping method-------------------
    //     for(int i = 1;i<arr.length;i++){
    //     int j = i;
    //    while( i>0 && arr[i-1]>arr[i] ){
    //     int temp = arr[i];
    //     arr[i] = arr[i-1];
    //     arr[i-1] = temp;
    //     i--;
    //    }
    //    i = j;
    // }
 }

 public static void selectionsorting(int[] arr) {/*pick the smallest element then add this at the beginning of the array */
    
   for(int i = 0;i<arr.length-1;i++){
    int min = i;
    for(int j = i+1;j<arr.length;j++){
        if(arr[j]<arr[min]){
            min = j;
        }
    }
    int temp = arr[min];
    arr[min] = arr[i];
    arr[i] = temp;

   }
 }

 public static void printarr(int[] arr) {
    for(int i = 0; i<arr.length; i++){
        System.out.print(arr[i]+" ");
    }
    System.out.println();
 }

 public static void bubblesorting(int[] arr) {/* in this sorting continous swapping of the largest of element is done like bubble */
    int n = arr.length;
    for(int k = n; k>1; k--){
        boolean swapped = false;
     for(int i = 0;i<k-1;i++){
    if(arr[i] > arr[i+1]){
        int temp = arr[i];
        arr[i] = arr[i+1];
        arr[i+1] = temp;
        swapped = true;
    }
 }
    if(!swapped) {
            break; 
        }
}

}
}
