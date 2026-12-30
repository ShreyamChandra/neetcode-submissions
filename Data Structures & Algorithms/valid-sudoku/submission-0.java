class Solution {
    public boolean isValidSudoku(char[][] board) {
        return checkRow(board) && checkColumn(board) && checkBox(board);
    }

    boolean checkRow(char[][] board){
        for(int row =0; row<9; row++){
            Set<Character> set = new HashSet<>();
            for(int col =0; col<9; col++){

                if(board[row][col]!='.'){
                    if(set.contains(board[row][col])){
                        return false;
                    }
                    set.add(board[row][col]);
                }
            }

        }

        return true;
    }

    boolean checkColumn(char[][] board){
        for(int row =0; row<9; row++){
            
            Set<Character> set = new HashSet<>();

            for(int col =0; col<9; col++){

                if(board[col][row]!='.'){
                    if(set.contains(board[col][row])){
                        return false;
                    }
                    set.add(board[col][row]);
                }

            }

        }

        return true;
    }

    boolean checkBox(char[][] board){

        for(int i =0; i<9; i++){

            Set<Character> set = new HashSet<>();
            int b_row = i/3; //box row
            int b_col = i%3; //box column

            for(int j=0;j<9; j++){
                char c= board[b_row*3+j/3][b_col*3+j%3];
                if(c!='.'){

                    if(set.contains(c)){return false;}
                    set.add(c);
                    
                }

            }

        }

        return true;
    }
}
