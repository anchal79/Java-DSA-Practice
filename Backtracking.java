
public class Backtracking{
    // public static void changearr(int arr[], int i, int val){
    //     //base case
    //     if(i==arr.length){
    //         printarr(arr);
    //         return;
    //     }
    //     //recurrsion
    //     arr[i]=val;
    //     changearr(arr, i+1, val+1);  //func call step 
    //     arr[i]=arr[i]-2;  //backtracking step

    // }
    // public static void printarr(int arr[]){
    //     for(int i=0; i<arr.length; i++){
    //         System.out.print(arr[i]+" ");
    //     }
    //     System.out.println();
    // }

    // public static void main(String args[]){
    //     int arr[]=new int[5];
    //     changearr(arr,0,1);
    //     printarr(arr);
    // }
    //.....................................................................................

    //     //subset
    //     engtpublic static void subsets(String str, String ans, int i){
    //         //base class
    //         if(i==str.lh()){
    //             if(ans.length()==0){
    //                 System.out.println("null");
    //             }else{
    //                 System.out.println(ans);
    //             }
    //             return;
    //         }
    //         //yes choice
    //         subsets(str, ans+str.charAt(i), i+1);
    //         //no choice
    //         subsets(str, ans, i+1);

    //     }
    //     public static void main(String args[]){
    //         String str="abc";
    //         subsets(str, " ", 0);
    //     }
    //.......................................................................................................
  
    //   //permutations     //O(n * n!)
    //   public static void permutation(String str, String ans){
    //     //base class
    //     if(str.length()==0){
    //         System.out.println(ans);
    //         return;
    //     }
    //     //recurrsion
    //     for(int i=0; i<str.length(); i++){
    //         char curr=str.charAt(i);
    //         String Newstr=str.substring(0,i)+str.substring(i+1);
    //         permutation(Newstr, ans+curr);
    //     }
    //   }
    //   public static void main(String args[]){
    //     String str="abc";
    //     permutation(str,"");
    //   }

    //n Queens
    // only seen 



    //RELEARN

    // //nQueens 
    // public static void main(String[] args) {
    //     int n=3;
    //     char[][] board= new char[n][n];//2d array

    //     // Initialize the board with '.' indicating empty cells
    //     for (int i = 0; i < n; i++) {
    //         for (int j = 0; j < n; j++) {
    //             board[i][j] = '.';
    //         }
    //     }

    //     // Start solving from the 0th row
    //     if (solveNQueens(board, 0)) {
    //         printBoard(board); // Print solution if found
    //     } else {
    //         System.out.println("No solution exists.");
    //     }

    // }
    // public static boolean solveNQueens(char[][] board, int row) {
    //     int n = board.length;
    
    //     // Base case: If we've placed queens in all rows, we're done
    //     if (row == n) {
    //         return true;
    //     }
    
    //     // Try placing a queen in each column of the current row
    //     for (int col = 0; col < n; col++) {
    //         // Check if it's safe to place the queen here
    //         if (isSafe(board, row, col)) {
    //             board[row][col] = 'Q'; // Place the queen
    
    //             // Recur to place queen in the next row
    //             if (solveNQueens(board, row + 1)) {
    //                 return true; // If successful, return true
    //             }
    
    //             board[row][col] = '.'; // Backtrack: Remove the queen
    //         }
    //     }
    
    //     // If no position is valid in this row, return false
    //     return false;
    // }
    // public static boolean isSafe(char[][] board, int row, int col) {
    //     int n = board.length;
    
    //     // Check the same column (above current row)
    //     for (int i = 0; i < row; i++) {
    //         if (board[i][col] == 'Q') return false;
    //     }
    
    //     // Check upper-left diagonal
    //     for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
    //         if (board[i][j] == 'Q') return false;
    //     }
    
    //     // Check upper-right diagonal
    //     for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
    //         if (board[i][j] == 'Q') return false;
    //     }
    
    //     // If no threats found, position is safe
    //     return true;
    // }
    // public static void printBoard(char[][] board) {
    //     for (char[] row : board) {
    //         for (char c : row) {
    //             System.out.print(c + " ");
    //         }
    //         System.out.println(); // Move to the next line after printing a row
    //     }
    // }

    //SUDOKO SOLVER
    public static void main(String[] args) {
        int[][] board = {
            {3, 0, 6, 5, 0, 8, 4, 0, 0},
            {5, 2, 0, 0, 0, 0, 0, 0, 0},
            {0, 8, 7, 0, 0, 0, 0, 3, 1},
            {0, 0, 3, 0, 1, 0, 0, 8, 0},
            {9, 0, 0, 8, 6, 3, 0, 0, 5},
            {0, 5, 0, 0, 9, 0, 6, 0, 0},
            {1, 3, 0, 0, 0, 0, 2, 5, 0},
            {0, 0, 0, 0, 0, 0, 0, 7, 4},
            {0, 0, 5, 2, 0, 6, 3, 0, 0}
        };

        if(solveSudoku(board)){
            printBoard(board);
        }else{
            System.out.println("soln doent exist");
        }
    }
    public static boolean solveSudoku(int[][] board){
        int n=board.length;

        for(int row=0; row<n; row++){
            for(int col=0; col<n; col++){
                if(board[row][col]==0){
                    //try 1 to 9 
                    for(int num=1; num<=9; num++){
                        //only if its safe 
                        if(isSafe(board, row, col ,num)){
                            //place the num
                            board[row][col]=num;

                            if (solveSudoku(board)) {
                                return true; // If board is solved, return true
                            }
                            
                            board[row][col]=0; //backtrack
                        }
                    }
                    return false;
                }
            }
        }
        return true;// all filled
    }
    public static boolean isSafe(int[][] board, int row, int col, int num) {
        // Check row
        for (int x = 0; x < 9; x++) {
            if (board[row][x] == num) return false;
        }
    
        // Check column
        for (int x = 0; x < 9; x++) {
            if (board[x][col] == num) return false;
        }
    
        // Check 3x3 box
        int startRow = row - row % 3;
        int startCol = col - col % 3;
    
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[startRow + i][startCol + j] == num) return false;
            }
        }
    
        return true; // Number can be safely placed
    }
    public static void printBoard(int[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println(); // Move to the next row
        }
    }
    
    



    
    
    
    



























}