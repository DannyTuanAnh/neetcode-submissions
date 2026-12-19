class Solution {
    public boolean isValidSudoku(char[][] board) {
        int[] row = new int[9];
        int[] col = new int[9];
        int[] box = new int[9];

        int bitRow;
        int bitCol;
        int bitBox;

        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                int boxIndex = (i/3) * 3 + (j/3);

                if(board[i][j] == '.') continue;

                int num = board[i][j] - '0';

                bitRow = 1 << num;
                bitCol = 1 << num;
                bitBox = 1 << num;

                if((bitBox & box[boxIndex]) != 0 || (bitRow & row[i]) != 0 || (bitCol & col[j]) != 0){
                    return false;
                }

                box[boxIndex] ^= bitBox;
                row[i] ^= bitRow;
                col[j] ^= bitCol;
            }
        }

        return true;
    }
}
