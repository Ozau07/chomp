/*
 * Implements a 2-D array of characters
 */

public class CharMatrix
{
    // Fields:
    char[][] b;  // this is the grid
    int count = 0;
    /*
     * Constructor: creates a grid with dimensions rows, cols,
     * and fills it with spaces
     */
    public CharMatrix(int rows, int cols) {
        b = new char[rows][cols];
        fillRect(0, 0, rows-1, cols-1, ' '); 
    }

    /*
     * Constructor: creates a grid with dimensions rows , cols ,
     * and fills it with the fill  character
     */
    public CharMatrix(int rows, int cols, char fill) {
        b = new char[rows][cols];
        fillRect(0, 0, rows-1, cols-1, fill);
    }

    /*
     * Returns the number of rows in grid
     */
    public int numRows() {
        return b.length; //
    }

    /*
     * Returns the number of columns in grid
     */
    public int numCols() {
        return b[0].length; //
    }

    /*
     * Returns the character at the indexes [row, col]
     */
    public char charAt(int row, int col){
        return b[row][col];
    }

    /*
     * Sets the character at index [row, col] to ch
     */
    public void setCharAt(int row, int col, char ch) {
        b[row][col]=ch;
    }

    /*
     * Returns true if the character at row, col is a SPACE,
     * false otherwise
     */
    public boolean isEmpty(int row, int col) {
        if(b[row][col]==' '){
            return true;
        }
        return false;
    }

    /*
     * Fills the given rectangle with the fill characters.
     * row0, col0 is the upper left corner and row1, col1 is the
     * lower right corner of the rectangle.
     */
    public void fillRect(int row0, int col0, int row1, int col1, char fill) {
        for(int r = row0; r<=row1; r++){
            for(int c = col0; c<=col1; c++){
                b[r][c]=fill;
            }
        }
    }

    /*
     * Fills the given rectangle with the SPACE characters.
     * row0, col0 is the upper left corner and row1, col1 is the
     * lower right corner of the rectangle.
     */
    public void clearRect(int row0, int col0, int row1, int col1) {
        for(int r = row0; r<=row1; r++){
            for(int c = col0; c<=col1; c++){
                b[r][c]=' ';
            }
        }
    }

    /*
     * Returns the count of all non-SPACE characters in row.
     */
    public int countInRow(int row) {
        for(int i = 0; i<=b.length; i++){
            if( b[row][i]!=' '){
                count++;
            }
            
        }
        return 0;
    }

    /*
     * Returns the count of all non-SPACE characters in col.
     */
    public int countInCol(int col) {
        for(int i = 0; i<=b.length; i++){
            if( b[i][col]!=' '){
                count++;
            }
        }
        return 0;
    }

    /*
     * Displays the contents of the matrix m
     */
    public void display () {
       for (int r = 0; r < b.length; r++) {
           for (int c = 0; c < b[0].length; c++) {
               System.out.print(b[r][c]);
           }
           System.out.println("");
       }
       System.out.println("");
    }

    public static void main (String[] args) {
        CharMatrix matrix = new CharMatrix(6, 9, 'b');
        
        //program in your test cases here. Invoke methods from the
        //object called matrix, like this:
        
        matrix.display();
    }
    
}









