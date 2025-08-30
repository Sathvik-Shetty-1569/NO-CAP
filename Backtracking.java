public class Backtracking {
    public static void main(String args[]){
    // int arr[] = new int [4];
    // // arraybacktrack(arr, 0,1);
    // // printarr(arr);
    // String str = "abc";
    // StringBuilder ans = new StringBuilder("");
    // // subset(str, ans, 0);
    // String ans1 = "";
    // permutation( ans1, str);

    char board [][]= new char[4][4]; 
    for(int i = 0;i<board.length;i++){
        for(int j = 0;j<board[0].length;j++){
            board[i][j] = '-';
        }
    }

    NQueen(board,0);


    }

    public static void printboard(char board[][]){
        for(int i = 0;i<board.length;i++){
            for(int j = 0; j<board.length;j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static boolean isSafe(char board[][], int row, int col){

        for(int i= 0;i<row;i++ ){
            if(board[i][col] == 'Q'){
                return false;
            }
        }

        for(int i = row-1, j = col-1;i>=0 && j >=0;i--,j--){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

         for(int i = row-1, j = col+1;i>=0 && j <board.length;i--,j++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        return true;
    }

    public static void NQueen(char board[][], int row){

        if(board.length == row){
            System.out.println("-------chess board---------");
            printboard(board);
            return;
        }

        for(int col = 0;col<board.length;col++){
            if(isSafe(board, row, col)){
            board[row][col] = 'Q';
            NQueen(board, row+1);
            board[row][col] = '-';
            }
            
        }
    }

    public static void permutation(String ans, String str){

        if(str.length() == 0){
            System.out.println(ans);
            return;
        }
        for(int i = 0;i<str.length();i++){
            char curr = str.charAt(i);
            String Newstr = str.substring(0, i) + str.substring(i+1);
            permutation(ans+curr, Newstr);
        }




    }

    public static void subset(String str, StringBuilder ans,int i ){

        if(i == str.length()){
            if(ans.length() == 0){
                System.out.print("null");
            }
            System.out.print(ans+", ");
            return;
        }
        subset(str, ans.append(str.charAt(i)), i+1);
        ans.deleteCharAt(ans.length()-1);
        subset(str, ans, i+1);
    }

    public static void printarr(int arr[]){
        for(int i = 0;i < arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void arraybacktrack(int arr[], int i, int v ){

        if(i == arr.length){
            printarr(arr);
            return;
        }
        arr[i] = v;
        arraybacktrack(arr, i+1, v+1);
        arr[i] = v-2;
    } 
}
