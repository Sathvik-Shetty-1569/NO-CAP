public class Backtracking {
    static int count = 0;
    public static void main(String args[]) {
        // int arr[] = new int [4];
        // // arraybacktrack(arr, 0,1);
        // // printarr(arr);
        // String str = "abc";
        // StringBuilder ans = new StringBuilder("");
        // // subset(str, ans, 0);
        // String ans1 = "";
        // permutation( ans1, str);
        // char board[][] = new char[1][1];
        // for (int i = 0; i < board.length; i++) {
        //     for (int j = 0; j < board[0].length; j++) {
        //         board[i][j] = '-';
        //     }
        // }
        // // NQueen(board, 0);
        // NHorse(board, 0);
        // System.out.println(NHorsep(board, 0));
        // System.out.println("Total ways of N Horse "+count);

        // System.out.println(Gridways(0, 0, 3, 3));
        // int sudoko [][] = {
        //     {0,0,8,0,0,0,0,0,0},
        //     {4,9,0,1,5,7,0,0,2},
        //     {0,0,3,0,0,4,1,9,0},
        //     {1,8,5,0,6,0,0,2,0},
        //     {0,0,0,0,2,0,0,6,0},
        //     {9,6,0,4,0,5,3,0,0},
        //     {0,3,0,0,7,2,0,0,4},
        //     {0,4,9,0,3,0,0,5,7},
        //     {8,2,7,0,0,9,0,1,3}
        // };

        // if(sudoko(sudoko, 0, 0)){
        // System.out.println("Solution Exist :");
        // printsudko(sudoko);
        // }
        // else{
        //     System.out.println("Solution doesn't Exist");
        // }
        

        int maze[][] = {
            {1,0,0,0},
            {1,1,0,1},
            {0,1,0,0},
            {1,1,1,1}
        };
        solvemaze(maze);


    }

    public static void printsol(int sol[][]){
        for(int i = 0;i<sol.length;i++){
            for(int j = 0;j<sol.length;j++){
                System.out.print(sol[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static boolean isSafeMaze(int maze[][], int x, int y){
        return (x >=0 && x < maze.length && y >= 0 && y <maze.length && maze[x][y] == 1);
    }

    public static boolean solvemazeutil(int maze [][], int x , int y, int sol[][]){
        if(x==maze.length-1 && y == maze.length-1 && maze[x][y] == 1){
            sol[x][y] = 1;
            return true;
        }
        if(isSafeMaze(maze,x,y)==true){
            if(sol[x][y] == 1){
                return false;
            }
            sol[x][y] = 1;
            if(solvemazeutil(maze, x+1, y, sol)){
                return true;
            }
            if(solvemazeutil(maze, x, y+1, sol)){
                return true;
            }
            sol[x][y] = 0;
            return false;
        }

        return false;
    }

    public static boolean solvemaze (int maze[][]){
        int sol [][] = new int [maze.length][maze.length];

        if(solvemazeutil(maze, 0,0,sol) != true){
            System.out.print("System doesn't exist");
            return false;
        }
        printsol(sol);
        return true;
    }

    public static void printsudko(int sudoko[][]){
        for(int i = 0;i<9;i++){
            for (int j = 0;j<9;j++){
                System.out.print(sudoko[i][j]+" ");
            }
                    System.out.println();

        }
    }

public static boolean isSafeSudoko(int sudoko[][], int digit, int row, int col){

for(int i = 0;i<9;i++){
    if(sudoko[row][i] == digit){
        return false;
    }
}

for(int i = 0;i<9;i++){
    if(sudoko[i][col] == digit){
        return false;
    }
}

int gr = (row/3)*3;
int gc = (col/3)*3;

for(int i = gr;i<gr+3;i++){
    for(int j = gc;j<gc+3;j++){
        if(sudoko[i][j] == digit){
            return false;
        }
    }
}

    return true;
}


    public static boolean sudoko(int sudoko [][], int row, int col){
        

if(row == 9){
    return true;
}

        int newrow = row;
        int newcol = col+1;
        if(col + 1 == 9){
            newrow = row +1;
            newcol = 0; 
        }

        if(sudoko[row][col] != 0 ){
            return sudoko(sudoko, newrow, newcol);
        }
        for(int digit = 1;digit<=9;digit++ ){
            if(isSafeSudoko(sudoko,digit, row, col)){
                sudoko[row][col] = digit;
                if(sudoko(sudoko, newrow, newcol)){
                    return true;
                }
                sudoko[row][col] = 0;
            }
        }
        return false;


    }



    public static int Gridways(int i, int j , int n , int m){

        if(i == n || j == m){
            return 0;
        }
        else if(i == n-1 && j == m-1){
            return 1;
        }
        int w1 = Gridways(i+1, j, n, m);
        int w2 = Gridways(i, j+1, n, m);

        return w1 + w2;
    }



public static void NHorse(char board [][],int row){
  if (board.length == row) {
            System.out.println("-------chess board---------");
            count++;
            printboard(board);
            return;
        }
        for(int j = 0;j<board.length;j++){
            if(isSafeH(board, row, j)){
                board[row][j] = 'H';
                NHorse(board, row+1);
                board[row][j] = '-';

            }
        }
    }

 public static boolean NHorsep(char board [][],int row){

  if (board.length == row) {
            System.out.println("-------chess board---------");
            count++;
            printboard(board);
            return true;
        }
        for(int j = 0;j<board.length;j++){
            if(isSafeH(board, row, j)){
                board[row][j] = 'H';

                if(NHorsep(board, row+1)){
                    return true;
                }

                board[row][j] = '-';

            }
        }
        return false;
    }

    public static void printboard(char board[][]) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }






    public static boolean isSafeH(char board[][], int row, int col) {

        if (row - 2 >= 0 && col - 1 >= 0) {
            if (board[row - 2][col - 1] == 'H') {
                return false;
            }
        }


        if (row - 2 >= 0 && col + 1 < board.length) {

            if (board[row - 2][col + 1] == 'H') {
                return false;
            }
        }



        if (row - 1 >= 0 && col - 2 >= 0) {

            if (board[row - 1][col - 2] == 'H') {
                return false;
            }
        }



        if (row - 1 >= 0 && col + 2 <board.length) {

            if (board[row - 1][col + 2] == 'H') {
                return false;
            }
        }

        return true;

    }

    public static boolean isSafeQ(char board[][], int row, int col) {

        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }

    public static void NQueen(char board[][], int row) {

        if (board.length == row) {
            System.out.println("-------chess board---------");
            printboard(board);
            return;
        }

        for (int col = 0; col < board.length; col++) {
            if (isSafeQ(board, row, col)) {
                board[row][col] = 'Q';
                NQueen(board, row + 1);
                board[row][col] = '-';
            }

        }
    }

    public static void permutation(String ans, String str) {

        if (str.length() == 0) {
            System.out.println(ans);
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char curr = str.charAt(i);
            String Newstr = str.substring(0, i) + str.substring(i + 1);
            permutation(ans + curr, Newstr);
        }

    }

    public static void subset(String str, StringBuilder ans, int i) {

        if (i == str.length()) {
            if (ans.length() == 0) {
                System.out.print("null");
            }
            System.out.print(ans + ", ");
            return;
        }
        subset(str, ans.append(str.charAt(i)), i + 1);
        ans.deleteCharAt(ans.length() - 1);
        subset(str, ans, i + 1);
    }

    public static void printarr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void arraybacktrack(int arr[], int i, int v) {

        if (i == arr.length) {
            printarr(arr);
            return;
        }
        arr[i] = v;
        arraybacktrack(arr, i + 1, v + 1);
        arr[i] = v - 2;
    }
}
