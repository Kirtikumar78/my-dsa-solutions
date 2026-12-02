class Solution {
    static boolean isSafe(int rowIndex,int colIndex,char board[][],int n){
        //left check
        int row = rowIndex;
        int col = colIndex;
        while(col>=0){
            if(board[row][col]=='Q'){
                return false;
            }
            col--;
        }
        
        //left upper check
        row = rowIndex;
        col = colIndex;
        while(col>=0 && row>=0){
            if(board[row][col]=='Q'){
                return false;
            }
            col--;
            row--;
        }

        // left down check
        row = rowIndex;
        col = colIndex;
        while(col>=0 && row<n){
            if(board[row][col]=='Q'){
                return false;
            }
            col--;
            row++;
        }
        return true;
    }
    static void solve(char board[][],int colIndex,List<List<String>> ans,int n){
        if(colIndex>=n){
            List<String> temp=new ArrayList<>();

            for(int i=0;i<n;i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }

        // travel each column by row
        for(int rowIndex=0;rowIndex<n;rowIndex++){
            if(isSafe(rowIndex,colIndex,board,n)){
                board[rowIndex][colIndex]='Q';
                solve(board,colIndex+1,ans,n);
                board[rowIndex][colIndex]='.';
                
            }
        } 
    }
    public List<List<String>> solveNQueens(int n) {
        char board[][]=new char[n][n];
        int colIndex=0;
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        List<List<String>> ans=new ArrayList<>();
        solve(board,colIndex,ans,n);
        return ans;

        
        
    }
}