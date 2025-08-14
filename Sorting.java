public class Sorting {
 public static void main(String[] args) {
    int arr[] = {5, 2, 8, 1, 3};
    //  bubblesorting(arr);
    //  printarr(arr);
    //  selectionsorting(arr);
 }

 public static void insertion(int[] arr ){
    for(int i = 0;i<arr.length;i++){
        int curr = i;
        int prev = i-1;
        while(prev >=0 && arr[prev] > arr[curr]){
            arr[prev+1] = arr[prev];
            prev--;
        }
        arr[prev+1] = arr[curr];
    }
 }

 public static void selectionsorting(int[] arr) {
    
     for(int i = 0; i<arr.length-1; i++){
        int min = i;
        for(int j = i+1; j<arr.length; j++){
            if(arr[min]>arr[j]){
               min = j;
            }
            
            }
            if(min == i) {
                continue; // No need to swap if the minimum is already in place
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

 public static void bubblesorting(int[] arr) {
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
