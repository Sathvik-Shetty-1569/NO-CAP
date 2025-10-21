import java.util.Arrays;

public class practice {
    public static void main(String args[]) {

        int arr[] = {4,  5, 6, 7, 0, 1, 2};
        int n = arr.length;
        int curr ;
        boolean count = false;
        int next;
       for(int i = 1;i<arr.length;i++){
        next = arr[i];
        curr = i-1;
        while(curr>=0 && next<arr[curr] ){
            arr[curr+1] = arr[curr];
            curr--;
        }
            arr[curr+1] = next;
       }

        System.out.println(Arrays.toString(arr));
    }
}
   
