import student.micro.*;
import static org.assertj.core.api.Assertions.*;
import student.tetris2.*;
// -------------------------------------------------------------------------
/**
 *  Test class for methods in StudentBoard
 *
 *  @author tejas20
 *  @version 2022.04.11
 */
public class StudentBoardTest
    extends TestCase
{
    //~ Fields ................................................................


    //~ Constructor ...........................................................

    // ----------------------------------------------------------
    /**
     * Creates a new StudentBoardTest test object.
     */
    public StudentBoardTest()
    {
        // The constructor is usually empty in unit tests, since it runs
        // once for the whole class, not once for each test method.
        // Per-test initialization should be placed in setUp() instead.
    }


    //~ Methods ...............................................................

    // ----------------------------------------------------------
    /**
     * Sets up the test fixture.
     * Called before every test case method.
     */
    public void setUp()
    {
        /*# Insert your own setup code here */
    }


    // ----------------------------------------------------------
    /*# Insert your own test methods here */
    /**
     * Testing the L piece
     */
    public void testLonRow0()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "#### #####"
            );
        // Rotate the L 3 times to the correct orientation
        Piece piece = Piece.getPiece(Piece.RIGHT_L, 3);

        // Now call place()
        int result = board.place(piece, new Point(4, 0));

        // Expect place() to be successful and fill a row
        assertThat(result).isEqualTo(Board.PLACE_ROW_FILLED);

        // place() doesn't clear the rows, only adds the pieces        
        // row 0 should be full
        int[] blocksInRows = board.getBlocksInAllRows();
        assertThat(blocksInRows[0]).isEqualTo(board.getWidth());
        // row 1 should have the three blocks from the back of the L
        assertThat(blocksInRows[1]).isEqualTo(3);
        assertThat(board.getColumnHeights()).isEqualTo(new int[] {
            1, 1, 1, 1, 2, 2, 2, 1, 1, 1});
             
       
    }
    
    /**
     * Testing the L piece
     */
    public void testLonRow01()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "#### #####"
            );
        // Rotate the L 3 times to the correct orientation
        Piece piece   = Piece.getPiece(Piece.RIGHT_L, 3);

        // Now call place()
        int result = board.place(piece, new Point(4, 0));
        boolean pos = board.hasBlockAt(new Point(4, 0));

        // Expect place() to be successful and fill a row
        assertThat(result).isEqualTo(Board.PLACE_ROW_FILLED);

        // expected result        
        StudentBoard expected = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "    ###   ",
            "##########"
            );
        

        assertThat(BoardUtilities.equals(board, expected)).isTrue();
        assertThat(pos).isTrue();
    }
    
    /**
     * Testing the L piece outofBounds
     */
    public void testplaceOUTBOUNDS()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "#### #####"
            );
        Piece piece = Piece.getPiece(Piece.RIGHT_L, 3);
        Point newPoint = new Point(0, 25);
        assertThat(board.place(piece, newPoint)).isEqualTo(Board.
            PLACE_OUT_BOUNDS);
        
    }
    
    /**
     * Testing L piece outofBounds
     */
    public void testplaceOUTBOUNDS2()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "#### #####"
            );
        Piece piece = Piece.getPiece(Piece.RIGHT_L, 3);
        Point newPoint = new Point(11, 0);
        assertThat(board.place(piece, newPoint)).isEqualTo(Board.
            PLACE_OUT_BOUNDS);
        
    }
    
    /**
     * Testing L piece outofBounds
     */
    public void testplaceOUTBOUNDS3()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "#### #####"
            );
        Piece piece = Piece.getPiece(Piece.RIGHT_L, 3);
        Point newPoint = new Point(-1, 1);
        assertThat(board.place(piece, newPoint)).isEqualTo(Board.
            PLACE_OUT_BOUNDS);
        
    }
    
    /**
     * Testing L piece outofBounds
     */
    public void testplaceOUTBOUNDS4()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "#### #####"
            );
        Piece piece = Piece.getPiece(Piece.RIGHT_L, 3);
        Point newPoint = new Point(1, -2);
        assertThat(board.place(piece, newPoint)).isEqualTo(Board.
            PLACE_OUT_BOUNDS);
        
    }
    
    /**
     * Testing L piece on a full row
     */
    public void testplaceROWFILLED()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "#### #####"
            );
        Piece piece = Piece.getPiece(Piece.STICK, 0);
        Point newPoint = new Point(4, 0);
        assertThat(board.place(piece, newPoint)).isEqualTo(Board.
            PLACE_ROW_FILLED);
        
    }
    
    /**
     * Testing L piece at a bad spot
     */
    public void testplacePLACEBAD()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "#### #####"
            );
        Piece piece = Piece.getPiece(Piece.STICK, 0);
        Point newPoint = new Point(0, 0);
        assertThat(board.place(piece, newPoint)).isEqualTo(Board.
            PLACE_BAD);
        
    }
    
    /**
     * Testing L piece at a good spot
     */
    public void testplacePLACEOK()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "          "
            );
        Piece piece = Piece.getPiece(Piece.STICK, 0);
        Point newPoint = new Point(0, 0);
        assertThat(board.place(piece, newPoint)).isEqualTo(Board.
            PLACE_OK);
        
    }
    
    /**
     * Testing the getcolumnHeight
     */
    public void testgetcolumnHeight()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "#### #####"
            );
        
        assertThat(0).isEqualTo(board.
            getColumnHeights()[4]);
        
    }
    
    /**
     * Testing the hasBlockAt
     */
    public void testhasBlockAt()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "#### #####"
            );
        
        assertThat(board.hasBlockAt(new Point(0, -1))).isEqualTo(true);
        
    }
    
    /**
     * Testing the hasBlockAt
     */
    public void testhasBlockAt2()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "#### #####"
            );
        
        assertThat(board.hasBlockAt(new Point(-1, 0))).isEqualTo(true);
        
    }
    
    /**
     * Testing the hasBlockAt
     */
    public void testhasBlockAt3()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "#### #####"
            );
        
        assertThat(board.hasBlockAt(new Point(11, 0))).isEqualTo(true);
        
    }
    
    /**
     * Testing the hasBlockAt
     */
    public void testhasBlockAt4()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "#### #####"
            );
        
        assertThat(board.hasBlockAt(new Point(0, 25))).isEqualTo(true);
        
    }
    /**
     * Testing the hasBlockAt
     */
    public void testhasBlockAt5()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "#### #####"
            );
        
        assertThat(board.hasBlockAt(new Point(0, 0))).isEqualTo(true); 
    }
    /**
     * Testing the hasBlockAt
     */
    public void testhasBlockAt6()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
            10, 24,
            "#### #####"
            );
        
        assertThat(board.hasBlockAt(new Point(0, 2))).isEqualTo(false); 
        
        
    }
    
    /**
     * Testing the clearRow
     */
    public void testClearRow()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
             10, 24,
             "#### #####"
             );
        assertThat(board.clearRows()).isEqualTo(false);
        
    }
    
    /**
     * Testing the clearRow
     */
    public void testClearRow2()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
             10, 24,
             "##########"
             );
        assertThat(board.clearRows()).isEqualTo(true);
        
    }
    
    /**
     * test the getWidth
     */
    public void testgetWidth()
    {
        StudentBoard board = new StudentBoard(2, 3);
        assertThat(board.getWidth()).isEqualTo(2);
    }
    
    /**
     * test the getHeight
     */
    public void testgetHeight()
    {
        StudentBoard board = new StudentBoard(2, 3);
        assertThat(board.getHeight()).isEqualTo(3);
    }
    
    /**
     *  test the getColumnHeights
     */
    public void testgetColumnHeights()
    {
        StudentBoard board = BoardUtilities.newBoard(StudentBoard.class,
             10, 24,
             "#### #####"
             );
        assertThat(0).isEqualTo(board.
            getColumnHeights()[4]);
    }
    
    

}
