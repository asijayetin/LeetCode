class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int n=mat.length;
        int m=mat[0].length;
        if(n*m != r*c) return mat;
        int[][] reshaped=new int[r][c];
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                int newrow=count/c;
                int newcol=count%c;
                reshaped[newrow][newcol]=mat[i][j];
                count++;
            }
        }
        return reshaped;
    }
}