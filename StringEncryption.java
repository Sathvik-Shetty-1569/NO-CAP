import java.util.*; 


public class StringEncryption {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str = sc.next();

        int arr[] = new int [str.length()];
        for(int i = 0;i<str.length();i++){
            char c = str.charAt(i);
            if(i == str.length()-1){
                arr[i] = i;
            }
            else{
                arr[i] = i+2+1;
            }
        }
        System.out.println(Arrays.toString(arr));

       
    }
}
