public class Coordinate {
    private int row;
    private int col;

    Coordinate(int row, int col){
        this.row = row;
        this.col = col;
    }

    /**gets the coordinate from a string
     * @param s the string containing the coordinate
     * @param example Coordinate.fromString("C4")
     * @return the coordinate converted from string
     */
    static Coordinate fromString(String s){
        s = s.toUpperCase();
        int col = s.charAt(0) - 'A';
        int row = Integer.valueOf(s.substring(1, 2))-1;
        return new Coordinate(row, col);
    }

    public String toString(){
        char letter = (char)('A' + col);
        return "" + letter + (row + 1);
    }

    /**returns the row of a coordinate
     * @param example c.getRow()
     * @return the row of the coordinate
     */
    public int getRow() {
        return row;
    }

    /**returns the column of a coordinate
     * @param example c.getCol()
     * @return the oclimn of the coordinate
     */
    public int getCol() {
        return col;
    }
}
