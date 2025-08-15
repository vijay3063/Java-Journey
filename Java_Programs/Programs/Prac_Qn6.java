import java.util.Arrays;

public class Prac_Qn6 {
    public static void miain(String[] args){
        int[][] matrix = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };
        System.out.println(Arrays.toString(Search(matrix,10)));
    }
    static int[] Search(int[][] matrix, int target){
        int rows = matrix.length;
        int cols = matrix[0].length;// be cautions, matrix may be empty

        if(rows == 1){
            return binarySearch(matrix, 0, 0, cols-1, target);
        }
        
        int rstart =0;
        int rend = rows-1;
        int cMid = cols / 2;
        //run the loop till 2 rows are remianing
        while(rstart<(rend-1)){ //while this is true it will have more than 2 rows
            int mid = rstart + (rend - rstart)/2;
            if(matrix[mid][cMid] == target){
                return new int[]{mid,cMid};
            } 
            if(matrix[mid][cMid] < target){
                rstart = mid;
            }
            else{
                rend = mid;
            }

        }

        //now we have two rows
        //check whether the target is in the colso of 2 rows
        if(matrix[rstart][cMid] == target){
            return new int[]{rstart, cMid};
        } 
        if(matrix[rstart+1][cMid] == target){
            return new int[]{rstart+1, cMid};
        }        
        //search in first half
        if(target<= matrix[rstart][cMid-1]){
            return binarySearch(matrix, rstart, 0, cMid-1, target);
        }
        //search in second half
        if(target>= matrix[rstart][cMid+1] && target <= matrix[rstart][cols-1]){
            return binarySearch(matrix, rstart, cMid+1, cols-1, target);
        }
        //search in third half
        if(target<= matrix[rstart+1][cMid-1]){
            return binarySearch(matrix, rstart+1, 0, cMid-1, target);
        }
        else{
            return binarySearch(matrix, rstart+1, cMid+1, cols-1, target);
        }

    }
    //search in the row provided between the cols provided
    static int[] binarySearch(int[][] matrix, int row, int cstart, int cend, int target){
        while(cstart<=cend){
            int mid = cstart + (cend-cstart)/2;
            if(matrix[row][mid] == target){
                return new int[]{row, mid};
            }
            if(matrix[row][mid] < target){
                cstart = mid+1;
            }
            else{
                cend = mid-1;
            }
        }
        return new int[]{-1,-1};
    }
}
