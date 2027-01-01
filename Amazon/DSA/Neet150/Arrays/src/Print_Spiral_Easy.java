import java.util.ArrayList;
import java.util.List;

public class Print_Spiral_Easy {


    public static List<Integer> printSpiral(int[][] matrix) {

        ArrayList<Integer> arl = new ArrayList<>();
        int sr = 0;
        int sc = 0;
        int ec = matrix[0].length - 1;
        int er = matrix.length - 1;

        while (sr <= er || sc <= ec) {
            for (int i = sc; i <= ec; i++) {
                arl.add(matrix[sr][i]);
            }
            sr++;
            for (int i = sr; i <= er; i++) {
                arl.add(matrix[i][ec]);
            }
            ec--;
            if (sr <= er) {
                for (int i = ec; i >= sc; i--) {
                    arl.add(matrix[er][i]);
                }
                er--;
            }
            if (sc <= ec) {
                for (int i = er; i >= sr; i--) {
                    arl.add(matrix[i][sc]);
                }
                sc++;
            }
        }
        return arl;
    }


    public static void main(String[] args) {


        int[][] matrix = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };
//        printSpiral(matrix1); // true
//        printSpiral(matrix2); // false
//        printSpiral(matrix3); // false
        ArrayList<Integer> arl = (ArrayList<Integer>) printSpiral(matrix); // false
        for (int n : arl) {
            System.out.println(n);
        }
    }

}
