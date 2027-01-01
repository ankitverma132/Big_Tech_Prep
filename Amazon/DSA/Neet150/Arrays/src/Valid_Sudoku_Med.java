import java.util.Arrays;
import java.util.HashSet;

public class Valid_Sudoku_Med {


    public static boolean isUniqueArray(char[] arr) {
        HashSet<Character> set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == '.') {
                continue;
            }
            if (set.contains(arr[i])) {
                return false;
            }
            set.add(arr[i]);
        }
        return true;
    }

    public static boolean isValidSudoku(char[][] board) {

        // Checking rows
        for (int i = 0; i < board.length; i++) {
            if (!isUniqueArray(board[i])) {
                return false;
            }
        }
        // Checking col
        for (int j = 0; j < board[0].length; j++) {
            char[] arr = new char[board.length];
            for (int i = 0; i < board.length; i++) {
                arr[i] = board[i][j];
            }
            if (!isUniqueArray(arr)) {
                return false;
            }
        }
        for (int i = 0; i < board.length; i = i + 3) {
            for (int j = 0; j < board[0].length; j = j + 3) {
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

    public static boolean isValidSudokuBtrAprch(char[][] board) {

        HashSet<Character>[] rows = new HashSet[board.length];
        HashSet<Character>[] cols = new HashSet[board.length];
        HashSet<Character>[] boxes = new HashSet[board.length];

        for (int i = 0; i < board.length; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == '.') {
                    continue;
                }
                int boxIndex = (i / 3) * 3 + (j / 3);
                if (rows[i].contains(board[i][j]) || cols[j].contains(board[i][j])
                        || boxes[boxIndex].contains(board[i][j])) {
                    return false;
                } else {
                    rows[i].add(board[i][j]);
                    cols[j].add(board[i][j]);
                    boxes[boxIndex].add(board[i][j]);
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
        char[][] board4 = {{'.', '8', '7', '6', '5', '4', '3', '2', '1'},
                {'2', '.', '.', '.', '.', '.', '.', '.', '.'},
                {'3', '.', '.', '.', '.', '.', '.', '.', '.'},
                {'4', '.', '.', '.', '.', '.', '.', '.', '.'},
                {'5', '.', '.', '.', '.', '.', '.', '.', '.'},
                {'6', '.', '.', '.', '.', '.', '.', '.', '.'},
                {'7', '.', '.', '.', '.', '.', '.', '.', '.'},
                {'8', '.', '.', '.', '.', '.', '.', '.', '.'},
                {'9', '.', '.', '.', '.', '.', '.', '.', '.'}};
        System.out.println(isValidSudokuBtrAprch(board1)); // true
        System.out.println(isValidSudokuBtrAprch(board2)); // false
        System.out.println(isValidSudokuBtrAprch(board3)); // false
        System.out.println(isValidSudokuBtrAprch(board4)); // false
    }


}
