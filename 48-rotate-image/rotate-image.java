class Solution {
    public void rotate(int[][] arr) {
          int res[][]=new int[arr.length][arr.length];
        
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                res[j][arr.length-i-1]=arr[i][j];
            }
        }
        for(int i=0;i<res.length;i++){
            for(int j=0;j<res.length;j++){
                arr[i][j]=res[i][j];
            }
        }
    }
}