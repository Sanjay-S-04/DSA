class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) {
        int len = boxGrid[0].length;
        int brd = boxGrid.length;
        char [][] res = new char[len][brd];
        for (int n = 0; n < brd; n++) 
        {
            int r = len - 1;
            int l = r - 1;

            while (l >= 0) {
                if (boxGrid[n][r] == '.' && boxGrid[n][l] == '#') {
                    boxGrid[n][r] = '#';
                    boxGrid[n][l] = '.';
                    r--;
                    l--;
                } else if (boxGrid[n][l] == '*') {
                    r = l - 1;
                    l = r - 1;
                } else if (boxGrid[n][r] != '.') {
                    r--;
                    if (l >= r) l = r - 1;
                } else {
                    l--;
                }
            }
        }
        for(int i = 0 ; i < brd ; i++)
        {
            for(int j = 0 ; j < len ; j++)
            {
                res[j][brd - 1 - i] = boxGrid[i][j];
            }
        }
        return res;
    }
}