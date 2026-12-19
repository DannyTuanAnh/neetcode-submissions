class Solution {
    public boolean isValidSudoku(char[][] board) {
        int[] row = new int[9];
        int[] col = new int[9];
        int[] box = new int[9];

        int mask;

        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                int boxIndex = (i/3) * 3 + (j/3);

                if(board[i][j] == '.') continue;

                mask = 1 << (board[i][j] - '0');

                if((mask & box[boxIndex]) != 0 || (mask & row[i]) != 0 || (mask & col[j]) != 0){
                    return false;
                }

                box[boxIndex] |= mask;
                row[i] |= mask;
                col[j] |= mask;
            }
        }

        return true;
    }
}
