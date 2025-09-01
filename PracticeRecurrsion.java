import java.util.*;
public class PracticeRecurrsion {
    static String digits[] ={"zero","one","two","three","four","five","six","seven","eight","nine"};
    public static void main(String args[]){
        // int arr [] = {3, 2, 4, 5, 6, 2, 7, 2, 2};
        // int key = 2;
        // printoccurrenceofTarget(arr, key);       
        // String str = "abc";
        // System.out.println(str.substring(1));
        // System.out.println(str.length());
        // // System.out.println(Arrays.toString(indices));
        // // printDigits(1968);
        // // lengthofString(str,0);
        // String str2 = "abcd";
        // // contigoussubstring(str2,0,0);
        // toh(3,"A","B","C");

    }

    public static void printoccurrenceofTarget(int arr[],int key){
        int indices[] = occurrenceofTarget(arr, key, 0, 0);
         for(int i = 0;i<indices.length;i++){
            System.out.println(indices[i]+" ");
        }
    }

    public static void toh(int n, String src, String hel, String des){
        if(n == 1){
            System.out.println("Disk "+n+" shifts from "+src+"->"+des);
            return;
        }

        toh(n-1,src,des,hel);
        System.out.println("Disk "+n+" shifts from "+src+"->"+des);
        toh(n-1, hel,src, des);

    }

public static void contigoussubstring(String str, int i, int j) {
    // Base case: if end index crosses length, stop
    if (i == str.length()) return;

    if (j == str.length()) {
        // move to next starting index
        contigoussubstring(str, i + 1, i + 1);
        return;
    }

    // Print substring from i to j
    System.out.println(str.substring(i, j + 1));

    // Increase end index
    contigoussubstring(str, i, j + 1);
}


    public static void lengthofString(String str,int i){
        if(i == str.length()){
           System.out.println(i);
           return;
        }
        lengthofString(str, i+1);

        
    }


    public static void printDigits(int n){
        if(n == 0){
            return;
        }
        int lastdigit = n%10;
        printDigits(n/10);
        System.out.print(digits[lastdigit]+" ");
    }

    public static int[] occurrenceofTarget(int arr[], int key, int i,int k){

        if(i ==arr.length){
            return new int[k];
        }
        if(arr[i] == key){
            int [] indices = occurrenceofTarget(arr, key, i+1, k+1);
            indices[k] = i;
            return indices;
        }
        else{
            return occurrenceofTarget(arr, key, i+1, k);
        }
        

    }
}
