public class Recurssion {
    public static void main(String args[]){
        int n = 3;
        // System.out.println(factorial(n));
        // reversenumber(n);
        // System.out.println();
        // listnumber(n);
        // System.out.println(sumoffirstn(n));
        // System.out.println(fibonacci(n));
        // for(int i = 0;i<n;i++){
        //    System.out.print( fibonacci(i)+" ");
        // }
        int arr[] = {1,2,3,6,5,3};
        int i =0;
        int key = 6;
        // int m = 3;
        // System.out.println(checksortedarray(arr, i));
        System.out.print(firstoccurence(arr,i,key));
        // System.out.print(lastoccurence(arr, arr.length-1,key));
        // System.out.println(power(key,m));

    }

    public static int power(int key, int n){
        if(n == 0){
            return 1;
        }
        if(n% 2 != 0){
        int halfpower = power(key, n/2) ;
        return halfpower * halfpower * key;

        }
        else{
            int halfpower  = power(key, n/2);
            return halfpower * halfpower;
        }


    }



      public static int lastoccurence(int arr[],int i,int key){
        if(i == 0 && arr[i] != key){
            return -1;
        }
        if(arr[i] == key){
            return i;
        }
        return lastoccurence(arr, i-1, key);
    }

    public static int firstoccurence(int arr[],int i,int key){
        if(i == arr.length-1 && arr[i] != key){
            return -1;
        }
        if(arr[i] == key){
            return i;
        }
        return firstoccurence(arr, i+1, key);

    }


    public static boolean checksortedarray(int arr[],int n){
        if(n == arr.length-1){
            return true;
        }
       if(arr[n] > arr[n+1]){
        return false;
       }
       return checksortedarray(arr, n+1);

    }





    public static int fibonacci(int n){
        if(n == 0 || n == 1){
            return n;
        }
        return fibonacci(n-1) + fibonacci(n-2);     
    }

    public static int sumoffirstn(int n){
        if(n==1){
            return 1;
        }
        return n + sumoffirstn(n-1);
    }

    public static void listnumber(int n){
        if(n==1){
            System.out.print(1+" ");
            return;
        }
        listnumber(n-1);
        System.out.print(n+" ");

    }

    public static void reversenumber(int n){
        if(n ==1){
            System.out.print(1);
            return ;
        }
        System.out.print(n+" ");
        reversenumber(n-1);


    }

    public static int factorial(int n){
        int sum ;
        if(n<=1){
        return 1;
        }
        return n* factorial(n-1) ;
    }
}
