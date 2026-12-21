class Solution {
    public boolean isValidSudoku(char[][] board) {

        HashSet<String> seen = new HashSet<>();

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                char ch = board[i][j];
                if(ch=='.') continue;
                String r = ch + "row-" + i;
                String c = ch + "col-" + j;
                String box = ch + "box-"  + ((i/3)*3+(j/3));
                if(seen.contains(r) || seen.contains(c) || seen.contains(box)){
                    return false;
                }else{
                    seen.add(r);
                    seen.add(c);
                    seen.add(box);
                }
            }
        }
        return true;
    }
}