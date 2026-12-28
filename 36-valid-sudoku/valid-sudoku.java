class Solution {
    public boolean isValidSudoku(char[][] board) {
        // boolean duplicate = false;
        // for(int i = 0; i < board.length; i++) {

        // for(int j = 0; j < board[i].length; j++) {
        //     for(int k = j + 1; k < board[i].length; k++) {
        //         if(board[i][j] == board[i][k]) {
        //             duplicate = true;
        //             break;
        //         }
        //     }
        // }
        // }
        // if(duplicate){
        //     return false;
        // }

        // for(int i = 0; i < board[0].length; i++) {

        // for(int j = 0; j < board.length; j++) {
        //     for(int k = j + 1; k < board.length; k++) {
        //         if(board[j][i] == board[k][i]) {
        //             duplicate = true;
        //             break;
        //         }
        //     }
        // }
        // }
        // if(duplicate){
        //     return false;
        // }
        // for(int i = 0; i < board.length; i++) {

        // for(int j = 0; j <= 2; j++) {
        //     for(int k = j + 1; k <= 2; k++) {

        // }

        for(int i = 0; i < 9; i++) {
            boolean[] seen = new boolean[9];
            for(int j = 0; j < 9; j++) {
                if(board[i][j] == '.') 
                    continue;
                int num = board[i][j] - '1';
                if(seen[num]) 
                    return false;
                seen[num] = true;
            }
        }
        for(int j = 0; j < 9; j++) {
            boolean[] seen = new boolean[9];
            for(int i = 0; i < 9; i++) {
                if(board[i][j] == '.') 
                    continue;
                int num = board[i][j] - '1';
                if(seen[num]) 
                    return false;
                seen[num] = true;
            }
        }
        for(int r = 0; r < 9; r += 3) {
            for(int c = 0; c < 9; c += 3) {
                boolean[] seen = new boolean[9];
                for(int i = r; i < r + 3; i++) {
                    for(int j = c; j < c + 3; j++) {
                        if(board[i][j] == '.') 
                            continue;
                        int num = board[i][j] - '1';
                        if(seen[num]) 
                            return false;
                        seen[num] = true;
                    }
                }
            }
        }
        return true;
    }
}