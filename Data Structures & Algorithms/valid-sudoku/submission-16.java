class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Character>[] rows = new HashSet[9];
        HashSet<Character>[] cols = new HashSet[9];
        HashSet<Character>[] boxes = new HashSet[9];

        for(int i=0;i<9;i++){
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }

        for(int r=0;r<9;r++){
            for(int co=0;co<9;co++){
                char c = board[r][co];
                if(c == '.') continue;

                if(rows[r].contains(c)) return false;
                rows[r].add(c);
                if(cols[co].contains(c)) return false;
                cols[co].add(c);

                int rowidx = (r/3)*3+co/3;
                if(boxes[rowidx].contains(c)) return false;
                boxes[rowidx].add(c);
            }

        }
        return true;
    }
}
