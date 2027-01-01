import java.util.Arrays;
import java.util.HashSet;

public class Valid_Sudoku_Med {


    public static boolean isUniqueArray(char[] arr) {
        HashSet<Character> set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == '.') {
                continue;
            }
            if(set.contains(arr[i])){
                return false;
            }
            set.add(arr[i]);
        }
        return true;
    }
    public static boolean isValidSudoku(char[][] board) {

        // Checking rows
        for (int i = 0; i < board.length; i++) {
            if(!isUniqueArray(board[i])){
                return false;
            }
        }
        // Checking col
        for (int j = 0; j < board[0].length; j++) {
            char[] arr = new char[board.length];
            for (int i = 0; i < board.length; i++) {
                arr[i] = board[i][j];
            }
            if(!isUniqueArray(arr)){
                return false;
            }
        }
        for (int i = 0; i < board.length; i=i+3) {
            for (int j=0; j < board[0].length; j=j+3) {
                HashSet<Character> set = new HashSet<>();
                for (int k = i; k < i + 3; k++) {
                    for (int l = j; l < j + 3; l++) {
                        if (board[k][l] == '.') {
                            continue;
                        }
                        if (set.contains(board[k][l])) {
                            return false;
                        }
                        set.add(board[k][l]);
                    }
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {

        char[][] board1 = {
                {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
                {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
                {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        char[][] board2 = {
                {'8', '3', '.', '.', '7', '.', '.', '.', '.'},
                {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
                {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        char[][] board3 = {
                {'.', '.', '.', '.', '5', '.', '.', '1', '.'},
                {'.', '4', '.', '3', '.', '.', '.', '.', '.'},
                {'.', '.', '.', '.', '.', '3', '.', '.', '1'},
                {'8', '.', '.', '.', '.', '.', '.', '2', '.'},
                {'.', '.', '2', '.', '7', '.', '.', '.', '.'},
                {'.', '1', '5', '.', '.', '.', '.', '.', '.'},
                {'.', '.', '.', '.', '.', '2', '.', '.', '.'},
                {'.', '2', '.', '9', '.', '.', '.', '.', '.'},
                {'.', '.', '4', '.', '.', '.', '.', '.', '.'}
        };
//        System.out.println(isValidSudoku(board1)); // true
//        System.out.println(isValidSudoku(board2)); // false
        System.out.println(isValidSudoku(board3)); // false
    }


}
