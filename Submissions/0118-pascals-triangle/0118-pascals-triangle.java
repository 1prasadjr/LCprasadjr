import java.util.*;

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ansList = new ArrayList<>();
        for(int i = 1; i <= numRows; i++){
            ansList.add(rowList(i));
        }
        return ansList;      
    }

    public List<Integer> rowList(int rows){
        List<Integer> values = new ArrayList<>();
        int ans = 1;
        values.add(1);
        for(int i = 1; i < rows; i++){
            ans = ans*(rows-i);
            ans = ans/(i);
            values.add(ans);
        }   
        return values;
    }
}

// Time Complexity => O(n^2)
// Space Complexity => O(1)



// TC = > O(n^3) approach :

    // public List<List<Integer>> generate(int numRows) {
    //     List<List<Integer>> ansList = new ArrayList<>();
    //     for(int row = 0; row < numRows; row++){
    //         List<Integer> temp = new ArrayList<>();
    //         for(int col = 0; col <= row; col++){
    //             temp.add(ncr(row, col));
    //         }
    //         ansList.add(temp);
    //     }
    //     return ansList;      
    // }

    // public int ncr(int n, int r){
    //     int res = 1;  // resultant
    //     for(int i = 0; i < r; i++){
    //         res = res*(n-i);
    //         res = res/(i+1);
    //     }
    //     return res;
    // }