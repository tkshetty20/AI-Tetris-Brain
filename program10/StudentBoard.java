import student.tetris2.*;
//-------------------------------------------------------------------------
/**
 *  Class where methods are implemented
 *  @author tejas20
 *  @version 2021.11.12
 */
public class StudentBoard 
    implements Board
{
    //~ Fields ................................................................
    private int width;
    private int height;
    private int[] columnHeights;
    private int[] blocksInAllRows;
    private boolean[][] grid;
    
    
    /**
     *  Getter method to get width 
     *  @return width Returns an integer
     */
    public int getWidth()
    {
        return this.width;
    }
    
    /**
     * Getter method to get height
     * @return height Returns an Integer
     */
    public int getHeight()
    {
        return this.height;
    }
    
    /**
     * Getter method to get ColumnHeights
     * @return columnHeights Returns an array
     */
    @Override
    public int[] getColumnHeights()
    {
        for (int x = 0; x < this.getWidth(); x++)
        {
            int x2 = 0;
            for (int y = 0; y < this.getHeight(); y++)
            {
                
                if (this.hasBlockAt(new Point(x, y)))
                {
                    x2 = y + 1;
                }
            }
            columnHeights[x] = x2; 
        }
        return columnHeights;
    }
    
    /**
     * Getter method for BlocksInAllRows
     * @return blocksInAllRows returns an array
     */
    @Override
    public int[] getBlocksInAllRows()
    {
        for (int x = 0; x < height; x++)
        {
            blocksInAllRows[x] = 0;
            for (int y = 0; y < width; y++)
            {
                if (this.hasBlockAt(new Point(y, x)))
                {
                    blocksInAllRows[x]++;                
                }
            }
        }
        return blocksInAllRows;
    }
    
    /**
     * Getter method for grid
     * @return grid Returns a 2d array
     */
    public boolean[][] getGrid()
    {
        return this.grid;
    }
    
    //~ Constructor ...........................................................

    // ----------------------------------------------------------
    /**
     * Initializes a newly created StudentBoard object.
     * @param width Passes an integer as parameter
     * @param height Passes an integer as parameter
     */
    public StudentBoard(int width, int height)
    {
        super();
        this.width = width;
        this.height = height;
        grid = new boolean [height][width];
        blocksInAllRows = new int[height];
        columnHeights = new int[width];
        /*# Do any work to initialize your class here. */
    }


    //~ Methods ...............................................................
    /**
     * Checks position for a block
     * @param point Passes a Point as a parameter
     * @return true Returns a boolean 
     */
    public boolean hasBlockAt(Point point)
    {
        int y = point.getY();
        int x = point.getX();
        if (x >= 0 && x < width && y >= 0 && y < height)
        {
            return grid[y][x];
        } 
        return true;
       
    }
    
    /**
     * Predefined constants, for use by place()
     */
    public static final int PLACE_OK = 0;
    /**
     * Predefined constants, for use by place()
     */
    public static final int PLACE_ROW_FILLED = 1;
    /**
     * Predefined constants, for use by place()
     */
    public static final int PLACE_OUT_BOUNDS = 2;
    /**
     * Predefined constants, for use by place()
     */
    public static final int PLACE_BAD = 3;
    
     /**
     * Attempts to add the body of a piece to the board.
     * Copies the piece blocks into the board grid.
     * Returns PLACE_OK for a regular placement, or PLACE_ROW_FILLED
     * for a regular placement that causes at least one row to be filled.
     *
     * Error cases:
     * If part of the piece would fall out of bounds, the placement
     * does not change the board at all, and PLACE_OUT_BOUNDS is returned.
     * If the placement is "bad"--interfering with existing blocks in the
     * grid--then the placement is halted partially complete and PLACE_BAD
     * is returned.
     * 
     * @param piece passes a Piece as a parameter
     * @param loc passes a Point as a parameter
     * @return Board.PLACE_OK returns a static int 
     */
    public int place(Piece piece, Point loc)
    {
        Point[] style = piece.getBody();
        for (int i = 0; i < style.length; i++)
        {
            int xPos = loc.getX() + style[i].getX();
            int yPos = loc.getY() + style[i].getY();
            if (xPos >= width || xPos < 0 || yPos >= height || yPos < 0)
            {
                return Board.PLACE_OUT_BOUNDS;
            }
            else if (hasBlockAt(new Point(xPos, yPos)))
            {
                return Board.PLACE_BAD;
            }
            
        }
        for (int i = 0; i < style.length; i++)
        {
            int xPos = loc.getX() + style[i].getX();
            int yPos = loc.getY() + style[i].getY();
            grid[yPos][xPos] = true;
            
        }
        this.getBlocksInAllRows();
        this.getColumnHeights();
        for (int j : blocksInAllRows)
        {
            if (j == this.getWidth())
            {
                return Board.PLACE_ROW_FILLED;
            }
        }
        return Board.PLACE_OK;
    }
    
    /**
     * Deletes rows that are filled all the way across, moving
     * things above down. Returns true if any row clearing happened.
     * 
     * @return false Returns a boolean
     */
    public boolean clearRows()
    {
        this.getBlocksInAllRows();
        this.getColumnHeights();
        for (int i = 0; i < this.blocksInAllRows.length; i++)
        {
            if (blocksInAllRows[i] == this.getWidth())
            {
                for (int x = i + 1; x < this.getHeight(); x++)
                {
                    blocksInAllRows[x - 1] = blocksInAllRows[x];
                    for (int c = 0; c < this.getWidth(); c++)
                    {
                        grid[x - 1][c] = grid[x][c];
                    }
                }
                for (int a = 0; a < this.getWidth(); a++)
                {
                    columnHeights[a] -= 1;
                }
                return true;
            }
        }
        return false;
    }
}
