class Solution {
    public boolean checkCOL(char[][]board,int num,int col){
        int c=0;
        for(int i=0;i<board.length;i++){
            if(board[i][col]==num){
                c++;
            }
        }
        return c==1;
    }
     public boolean checkROW(char[][]board,int num,int row){
        int c=0;
        for(int j=0;j<board[0].length;j++){
            if(board[row][j]==num){
                c++;
            }
        }
        return c==1;
    }
    public boolean checkBOX(char[][]board,int row,int col,int num){
        int rowStart=(row/3)*3;
        int colStart=(col/3)*3;
        int c=0;
        for(int i=rowStart;i<rowStart+3;i++){
            for(int j=colStart;j<colStart+3;j++){
                if(board[i][j]==num){
                    c++;
                }
            }
        }
        return c==1;
    }
    public boolean isValidSudoku(char[][] board) {
        int n=board.length;
        int m=board[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(board[i][j]=='.')continue;
                if(!checkROW(board,board[i][j],i) || !checkCOL(board,board[i][j],j)||!checkBOX(board,i,j,board[i][j])){
                    return false;
                }
            }
        }
        return true;
    }
}
