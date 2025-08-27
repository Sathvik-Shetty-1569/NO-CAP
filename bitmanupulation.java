import java.util.*;
class bitmanupulation {
    public static void main(String args[]){
        // System.out.println(binaryconversion(100));
        // System.out.println(decimalconversion(4));
        // bitwise(5,6);
        // evenorodd(4);
        // System.out.println(getith(5,2));
        // System.out.println(setith(5,1));
        // System.out.println(clearith(10,1));
        // System.out.println(updateithbit(10,1,0));
        // System.out.println(clearlastithbits(15,2));
        // System.out.println(clearrange(10,2,4));
        // System.out.println(powercheck(8));
        // System.out.println(countsetbits(10));
        // System.out.println(fastexponential(3,5));
        // System.out.println(modulusexponentiation(2,10,100));
        // System.out.println(swapint(3,4)[0]+" , "+swapint(3, 4)[1]);
        // System.out.println(addone(1));
        uppercasetolowercase();

    }

    public static void uppercasetolowercase(){
        for(char ch= 'A';ch <= 'Z'; ch++ ){
            System.out.print((char)(ch | ' ')+" ");
        }
    }

    

    public static int addone(int a){
        int i = -~a;
        return i;
    }

    public static int[] swapint(int i, int j){
        int a []= new int [2];
        
        i = i^j;
        j = i^j;
        i= i^j;
        a[0] = i;
        a[1] = j;
        return a;
    }

    public static int modulusexponentiation(int n, int p,int m){

        int ans = 1;
        n = n % m; 
        while(p>0){
            if((p&1) != 0){
                ans = (ans * n) %m;
            }
            n = (n * n) % m;
            p = p>>1;

        }
        return ans;
    }

    public static int fastexponential(int n, int p){

        int ans = 1;

        while(p>0){
            if((p&1) != 0){
                ans = ans * n;
            }
            n = n * n;
            p = p>>1;

        }
        return ans;
    }

    public static int countsetbits(int num){
        int count = 0;
        while(num>0){
            if((num&1) != 0){
                count ++;
            }
            num = num >> 1;
        }
        return count;
    }
    public static boolean powercheck(int num){
        if((num & num-1 )== 0){
            return true;
        }
        else{
            return false;
        }
    }

    public static int clearrange(int num, int i , int j){
        int a = ~0<<(j+1);
        int b = (1<<i) -1;
        
        return num & (a|b);
    }

    public static int clearlastithbits(int num, int pos){
        int uppos = ~0;
        return num & uppos<<pos;
    }
    public static int updateithbit(int num, int p, int b){
        if(b == 0){
            return clearith(num, p);
        }
        else if(b==1){
            return setith(num, b);
        }
        else{
            return -1;
        }
    }

    public static int clearith(int n, int i){

        return n ^ 1<<i;
    }

    public static int setith(int n, int i ){

        int s = n | 1<<i;
        return s;
    }

    public static int getith(int n , int p){
        int r = n & (1<<p);
        if(r==0){
            return 0;
        }
        else{
            return 1;
        }
    }



    public static void evenorodd(int i){
        int r = i&1;
        if(r == 1){
            System.out.println("Odd number");
        }
        else{
            System.out.println("Even number");
        }
    }

    public static void bitwise(int i,int j){
        int a = i&j;
        System.out.println("And "+a);
        int o = i|j;
        System.out.println("OR "+o);
        int xor = i^j;
        System.out.println("XOR "+xor);
        int binary1s = ~i;
        System.out.println("Binary of 1's Compilement "+binary1s);
        System.out.println("LEFT SHIFT BY 2 "+(i<<2)); // (a<<b) = a*2^b
        System.out.println("RIGHT SHIFT BY 2 "+(i>>2)); // (a>>b) = a/2*b

    }

    public static int decimalconversion(int num){
        int sum = 0;
        int place = 1;
        while(num>0){
            int r = num%2;
            sum = (r*place)+ sum;
            place *= 10;   // move to next binary digit
            num = num/2; 
        }

        return sum;
    }

    public static int binaryconversion(int num){
        int i = 0;
        double sum = 0;
        while(num>0){
            int l = num%10;
            if(l == 1){
            sum = sum + Math.pow(2,i);
            }
            num = num/10;
            i++;
            
        }
        return (int)sum;
    }
}