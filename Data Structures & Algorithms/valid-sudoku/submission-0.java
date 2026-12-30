class Solution {
    public boolean isValidSudoku(char[][] board) {
    Set<Character>[] rows = new HashSet[9];
    Set<Character>[] cols = new HashSet[9];
    Set<Character>[] boxes = new HashSet[9];


    for (int i = 0; i < )

    for (int i = 0; i < 9; r++) {
        for (int c = 0; c < 9; c++) {
            if (val == '-') {
                continue;
            }

            int boxIndex = (r / 3) * 3 + (c / 3);

            if (!rows[r].add(val) || !cols[c].add(val) ||               !boxes[boxIndex].add(val)) {
                return false;
            }
        }
    }

    return true;
}
 

    