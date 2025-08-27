public class practice {
    public static void main(String args[]) {
        int arr[] = {3, 4, 2, 1, 5};
        bubblesorting(arr);
        printarr(arr);
    }

   

    public static void bubblesorting(int arr[]) {
        for (int k = arr.length - 1; k > 0; k--) {
            for (int i = 0; i < k; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp; 
                }
            }
        }
    }


    public static void printarr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
