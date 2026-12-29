class Solution {
    public void rotate(int[][] matrix) {
        int s = matrix.length -1;
      int i =0;
      while(i < s) {
          int[] temp = matrix[i];
          matrix[i] = matrix[s];
          matrix[s] = temp;
          i++;
          s--;
      }
      
      for(int j =0; j< matrix.length; j++) {
          for(int k = j+1; k<matrix.length; k++) {
              int t = matrix[j][k];
              matrix[j][k] = matrix[k][j];
              matrix[k][j] = t;
          }
      }
    }
}
