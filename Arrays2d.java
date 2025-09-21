import java.util.*;
public class Arrays2d {
    public static void main(String args[]){
        int matrix[][] = {{10,20,30,40},
                          {15,25,35,45},
                          {27,29,37,48},
                          {32,33,39,50}};

                          
        int n  = matrix.length-1;
        int m = matrix[0].length-1;
        int key = 33;

        // largest(matrix);
        // spiral(matrix,n,m);
        // System.out.print("Diagonal sum is "+diagonal(matrix, n,m));
        searchsortedmatrix(matrix, n,m,key);
       
        

    }
    public static void searchsortedmatrix(int matrix[][], int n , int m,int key){
        int i = 0;
        int j = m;
        int s = matrix[i][j];
        int c = 0;

        while(i <= n && j >= 0 ){
            if(key < s){
                j--;
                s=matrix[i][j];
            }
            else if(key> s){
                i++;
                s=matrix[i][j];

            }
            else{
                c= 1;
                System.out.println("Target Found at Matrix"+"["+i+"]"+"["+j+"]");
                break;
            }
        }
        if(c ==0){
        System.out.println("Target Not found");
        }
    }

    public static int diagonal(int matrix[][], int n, int m){
        int sum = 0;

        for(int i = 0;i<n;i++){
            sum+= matrix[i][i];

            if(i!= n-i-1){
                sum+=matrix[i][n-i-1];
            }
        }

        return sum;
    }

    public static void spiral(int matrix[][], int n, int m){
        int startrow = 0;
        int endrow  = n -1;
        int startcol = 0;
        int endcol = m-1;

        while(startrow<=endrow && startcol <=endcol){
            //top
           for(int j = startcol; j<=endcol;j++){
            System.out.print(matrix[startrow][j]);
           }
           System.out.println();
           //right

           for(int i = startrow+1; i<= endrow;i++){
            System.out.print(matrix[i][endcol]);
           }
           System.out.println();

           //bottom

           for(int j = endcol-1; j>=startcol;j--){
            System.out.print(matrix[endrow][j]);
           }
           System.out.println();

           //left
           for(int i = endrow-1; i>= startrow+1;i--){
            System.out.print(matrix[i][startcol]);
           }
           System.out.println();

           startrow++;
         endrow--;
         startcol++;
         endcol--;
           
        }
    }

    public static void largest(int matrix[][]){
         
        int max = Integer.MIN_VALUE;
        for(int i = 0;i<matrix.length;i++){
            for(int j = 0;j<matrix[0].length;j++){
                if(matrix[i][j]> max){
                    max = matrix[i][j];
                }
            }
        }



        System.out.println("Largest element is "+max);
    }
}
