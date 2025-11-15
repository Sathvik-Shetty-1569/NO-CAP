import java.util.Arrays;

public class Strings {
    public static void main(String args[]) {
        String str = "WNEENESENNN";
        String str1 = "apple";
        String str2 = "banana";
        String str3 = "hi my name is sathvik shetty";
        String str4 = "aabbcd";

        // System.out.println(str1.compareTo(str2));

        // palindrome(str);
        // largeststring(str1,str2);
        // System.out.println(shortestpath(str));

        // System.out.println(Uppercasefirstletter(str3));
        // System.out.println(CompressString(str4));
        // Anagrams();
        // CountVowels();
        // System.out.println(reverseStringrecurrsion("Abcd"));
        reverseString("kivhtaS");
    }

    public static void reverseString(String s){
        int n = s.length();

        char str [] = s.toCharArray();
        int l = 0;
        int r = n-1;

        while(l<r){
            str[l] = s.charAt(r);
            str[r] = s.charAt(l);

            r--;
            l++;
        }

        String result = new String(str);

        System.out.println(str);
    }

    public static String reverseStringrecurrsion(String str){
        
        if(str.length()<=1){
            return str;
        }

        return reverseStringrecurrsion(str.substring(1)) + str.charAt(0);

    }

    public static void CountVowels() {
        String s = "ABCD";
        int count = 0;
        s = s.toLowerCase();
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == 'a' ||s.charAt(i) == 'e' ||s.charAt(i) == 'i' ||s.charAt(i) == 'o' ||s.charAt(i) == 'u') {
                count++;
            }
        }
         System.out.println(count);
    }

    public static void Anagrams() {
        String str1 = "heart";
        String str2 = "earth";

        str1.replace(" ", "");

        if (str1.length() == str2.length()) {

            str1 = str1.toLowerCase();
            str2 = str2.toLowerCase();

            char string1[] = str1.toCharArray();
            char string2[] = str2.toCharArray();

            Arrays.sort(string1);
            Arrays.sort(string2);

            boolean value = Arrays.equals(string2, string1);

            if (value) {
                System.out.println("Given Strings are Anagrams");
            } else {
                System.out.println("Given Strings are not Anagrams");
            }
        } else {
            System.out.println("Given Strings are not Anagrams");
        }

    }

    public static String CompressString(String str) {
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < str.length(); i++) {
            Integer count = 1;
            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }
            sb.append(str.charAt(i));
            if (count > 1) {

                sb.append(count.toString());
            }
        }
        return sb.toString();
    }

    public static String Uppercasefirstletter(String str3) {
        StringBuilder str = new StringBuilder("");
        char c = str3.charAt(0);
        str.append(Character.toUpperCase(str3.charAt(0)));

        for (int i = 1; i < str3.length(); i++) {
            if (i < str3.length() - 1 && str3.charAt(i) == ' ') {
                str.append(str3.charAt(i));
                i++;
                str.append(Character.toUpperCase(str3.charAt(i)));
            } else {
                str.append(str3.charAt(i));
            }
        }
        return str.toString();

    }

    public static void largeststring(String str1, String str2) {
        if (str1.compareTo(str2) > 0) {
            System.out.println("The largest String is " + str1);
        } else if (str1.compareTo(str2) < 0) {
            System.out.println("The largest String is " + str2);
        } else {
            System.out.println("Both are Equal");
        }
    }

    public static float shortestpath(String str) {
        int x = 0;
        int y = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'W') {
                x--;
            } else if (str.charAt(i) == 'E') {
                x++;
            } else if (str.charAt(i) == 'S') {
                y--;
            } else if (str.charAt(i) == 'N') {
                y++;
            } else {
                System.out.println("Wrong direction");
                return -1;
            }

        }
        int x1 = x * x;
        int y1 = y * y;
        return (float) Math.sqrt(x1 + y1);
    }

    public static void palindrome(String str) {
        int l = 0;
        int r = str.length() - 1;

        while (l <= r) {
            if (str.charAt(l) != str.charAt(r)) {
                System.out.print("The given string is not the Palindrome");
                return;
            }
            l++;
            r--;
        }
        System.out.println("The given string is Palindrome");
    }
}
