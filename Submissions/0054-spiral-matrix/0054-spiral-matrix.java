class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();

        int m = matrix.length, n = matrix[0].length;
        int startingCol = 0, endingCol = n-1;
        int startingRow = 0, endingRow = m-1;

        while (startingCol <= endingCol && startingRow <= endingRow) {
            for(int col = startingCol; col <= endingCol; col++) {
                result.add(matrix[startingRow][col]);
            }
            startingRow++;
            for(int row = startingRow; row <= endingRow; row++){
                result.add(matrix[row][endingCol]);
            }
            endingCol--;

            if(startingRow <= endingRow) {
                for(int col = endingCol; col >= startingCol; col--) {
                    result.add(matrix[endingRow][col]);
                }
                endingRow--;
            }if(startingCol <= endingCol){
                for(int row = endingRow; row >= startingRow; row--){
                    result.add(matrix[row][startingCol]);
                }
                startingCol++;
            }
        }
        return result; 
    }
}

// Time complexity	O(m*n)
// Output space	O(m*n)