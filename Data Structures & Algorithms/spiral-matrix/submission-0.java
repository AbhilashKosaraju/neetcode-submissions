class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        
        if(matrix.length == 0) return result;
        
        int beginRow = 0;
        int endRow = matrix.length -1;
        int beginCol =0;
        int endCol = matrix[0].length -1;
        
        while(beginRow <= endRow && beginCol <= endCol) {
            
            for(int i = beginCol; i<= endCol; i++){
                result.add(matrix[beginRow][i]);
            }
            
            beginRow ++;
            
            for(int j = beginRow; j<= endRow; j++){
                result.add(matrix[j][endCol]);
            }
            
            endCol--;
            if(beginRow <= endRow) {
                for(int i = endCol; i >=beginCol ; i--) {
                    result.add(matrix[endRow][i]);
                }
            }
            
            endRow--;
            if(beginCol <=endCol) {
                for(int j =endRow; j >= beginRow; j--) {
                    result.add(matrix[j][beginCol]);
                }
            }
            
            beginCol++;
            
        }
        return result;
    }
}
