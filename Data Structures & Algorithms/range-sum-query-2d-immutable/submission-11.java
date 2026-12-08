class NumMatrix {

    int[][] myMatrix;

    public NumMatrix(int[][] matrix) {
        myMatrix = new int[matrix.length + 1][matrix[0].length + 1];
        for(int i = 1; i < myMatrix.length; i++){
            for(int j = 1; j < myMatrix[0].length; j++){
                myMatrix[i][j] = myMatrix[i-1][j] + myMatrix[i][j-1] + matrix[i-1][j-1] - myMatrix[i-1][j-1];
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        return myMatrix[row2+1][col2+1] - myMatrix[row2+1][col1] - myMatrix[row1][col2+1] + myMatrix[row1][col1];
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */