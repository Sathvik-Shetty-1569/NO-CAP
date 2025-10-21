import java.util.Arrays;

public class practice {
    public static void main(String args[]) {

    int arr []= {4,2, 0,6,3,2,5};
    int l[] = new int[arr.length];
    int r[] = new int[arr.length];

    l[0] = arr[0];
    for(int i = 1;i<arr.length;i++){
        l[i] = Math.max(arr[i], l[i-1]);
    }
     r[arr.length-1] = arr[arr.length-1];
    for(int i = arr.length-2;i>=0;i--){
        r[i] = Math.max(arr[i], r[i+1]);
    }

    int tpw =0;

    for(int i = 0;i<arr.length;i++){
        int height = Math.min(l[i],r[i]);
        tpw = tpw + (height - arr[i]);
    }
    System.out.println(tpw);
    }
}
   
