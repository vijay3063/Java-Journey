
public class N_Knights_withBackTracking{
    public static void main(String[] args){
        int n = 4;
        boolean[][] board = new boolean[n][n];
        nKnights(board, 0, 0, n);
    }
    
    static void nKnights(boolean[][] board, int row, int col, int target){
        if(row ==  board.length - 1 && col == board.length){
            return;
        }
        
        if(target == 0){
            display(board);
            System.out.println();
            return;
        }
        
        
        if(col == board.length){
            nKnights(board, row+1, 0, target);
            return;
        }
        
        if(isSafe(board, row, col)){
            board[row][col] = true;
            nKnights(board, row, col+1, target-1);
            board[row][col] = false;
        }
        
        nKnights(board, row, col+1, target);
    }
    
    static boolean isSafe(boolean[][] board, int row, int col){
        if(inValid(board, row - 2, col + 1)){
            if(board[row - 2][col + 1]){
                return false;
            }
        }
        
        if(inValid(board, row - 2, col - 1)){
            if(board[row - 2][col - 1]){
                return false;
            }
        }
        
        if(inValid(board, row - 1, col + 2)){
            if(board[row - 1][col + 2]){
                return false;
            }
        }
        
        if(inValid(board, row - 1, col - 2)){
            if(board[row - 1][col - 2]){
                return false;
            }
        }
        
        return true;
    }
    
    static boolean inValid(boolean[][] board, int row, int col) {
        if(row >= 0 && row < board.length && col >= 0 && col < board.length){
            return true;
        }
        return false;
    }
    
    static void display(boolean[][] board){
        for(boolean[] row : board){
            for(boolean element : row){
                if(element == true){
                    System.out.print("K ");
                } else{
                    System.out.print("_ ");
                }
            }
            System.out.println();
        }
    }
}
