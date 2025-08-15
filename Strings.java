public class Strings {
    public static void main(String args[]){
        String str = "bhalehale";

        palindrome(str);
    }

    public static void palindrome(String str){
        int l = 0;
        int r = str.length()-1;

        while(l<=r){
            if(str.charAt(l)!= str.charAt(r)){
                System.out.print("The given string is not the Palindrome");
                return;
            }
            l++;
            r--;
        }
        System.out.println("The given string is Palindrome");
    }
}
