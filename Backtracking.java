public class Backtracking {
    public static void main(String args[]){
    int arr[] = new int [4];
    // arraybacktrack(arr, 0,1);
    // printarr(arr);
    String str = "abc";
    String ans = "";
    subset(str, ans, 0);


    }

    public static void subset(String str, String ans,int i ){

        if(i == str.length()){
            if(ans.length() == 0){
                System.out.print("null");
            }
            System.out.print(ans+", ");
            return;
        }
        subset(str, ans + str.charAt(i), i+1);
        subset(str, ans, i+1);
    }

    public static void printarr(int arr[]){
        for(int i = 0;i < arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void arraybacktrack(int arr[], int i, int v ){

        if(i == arr.length){
            printarr(arr);
            return;
        }
        arr[i] = v;
        arraybacktrack(arr, i+1, v+1);
        arr[i] = v-2;
    } 
}
