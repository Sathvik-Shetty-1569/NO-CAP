public class Recurrsion2 {
    public static void main(String args[]){
        int i = 0;
        String str ="appnaacollege";
        boolean map [] = new boolean[26];
        // System.out.println(tilingproblem(5));

        // StringBuilder newstr = new StringBuilder("");
        // removeduplicates(str,i,map,newstr);
        // System.out.println(friendsPairing(4));
        // printBinStrings(4,lastPlace,str)    
        int lastplace = 0;
        int n = 3;
        String s = "";

        binary(lastplace,n,s);
    }

    public static void binary(int lastPlace,int n, String s){
        if(n ==0){
            System.out.println(s);
            return;
        }
            binary(0, n-1, s + "0");
         if(lastPlace == 0){
            binary(1, n-1, s+"1");
         }

    }

    
    public static void removeduplicates(String str, int i, boolean map[],StringBuilder newstr){
        if(i == str.length()){
            System.out.println(newstr);
            return;
        }
        char Currchar = str.charAt(i);
        if(map[Currchar - 'a'] == true){
            removeduplicates(str, i+1, map,newstr);
        }
        else{
            map[Currchar - 'a'] =true;
            removeduplicates(str, i+1, map, newstr.append(Currchar));


        }

    }


    public static int friendsPairing(int n){
        if(n ==1 || n ==2){
            return n;
        }
        int fnm1 = friendsPairing(n-1);
        int fnm2 = friendsPairing(n-2);
        int pairWays = (n-1) * fnm2;

        int totalways = fnm1 + pairWays;
        return totalways;
    }


    public static int tilingproblem(int n){
        if(n == 0 || n ==1){
            return 1;
        }
        return tilingproblem(n-1) + tilingproblem(n-2);
    }
}
