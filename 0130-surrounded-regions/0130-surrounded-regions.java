class Solution {
    class Pair{
        int row;
        int col;
        Pair(int row,int col){
            this.row=row;
            this.col=col;
        }
    }
    public void solve(char[][] board) {
        int n=board.length;
        int m=board[0].length;
        Queue<Pair> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(board[i][0]=='O') {
                board[i][0]='#';
                q.add(new Pair(i,0));
            }
            if(board[i][m-1]=='O'){
                board[i][m-1]='#';
                q.add(new Pair(i,m-1));
            }
        }
        for(int j=0;j<m;j++){
            if(board[0][j]=='O'){
                board[0][j]='#';
                q.add(new Pair(0,j));
            }
            if(board[n-1][j]=='O'){
                board[n-1][j]='#';
                q.add(new Pair(n-1,j));
            }
        }
        while(q.size()>0){
            Pair front=q.remove();
            int row=front.row;
            int col=front.col;
            if(row-1>=0 && board[row-1][col]=='O'){
                board[row-1][col]='#';
                q.add(new Pair(row-1,col));
            }
            if(row+1<n && board[row+1][col]=='O'){
                board[row+1][col]='#';
                q.add(new Pair(row+1,col));
            }
            if(col+1<m && board[row][col+1]=='O'){
                board[row][col+1]='#';
                q.add(new Pair(row,col+1));
            }
            if(col-1>=0 && board[row][col-1]=='O'){
                board[row][col-1]='#';
                q.add(new Pair(row,col-1));
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(board[i][j]=='#') board[i][j]='O';
                else if(board[i][j]=='O') board[i][j]='X';
            }
        }
    }
}