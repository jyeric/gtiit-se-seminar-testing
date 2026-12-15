package cn.edu.gtiit.game2048;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import cn.edu.gtiit.game2048.Board.Direction;

import java.util.Set;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sample tests for {@link Board}. Extend this class with your own tests (Phase 2).
 *
 * <p>Tip: {@link Board#of(int[][])} builds a board with exactly the cells you want and no
 * random tiles, so the expected result of a move is fully determined.
 */
@DisplayName("Board")
class BoardTest {

    /** Returns the values of all cells of a board, row by row. */
    private static int[][] valuesOf(Board board) {
        int n = board.getSize();
        int[][] values = new int[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                values[r][c] = board.getCell(r, c).getValue();
            }
        }
        return values;
    }

    @Test
    @DisplayName("Board.of creates a board with exactly the given cells and score 0")
    void ofCreatesTheGivenBoard() { // test Of
        int[][] values = {
                {2, 0, 0, 0},
                {0, 4, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 8},
        };
        Board board = Board.of(values);
        assertEquals(4, board.getSize());
        assertEquals(0, board.getScore());
        assertArrayEquals(values, valuesOf(board));
    }

    @Test
    @DisplayName("moving left merges two equal tiles and adds the new tile to the score")
    void moveLeftMergesTwoEqualTiles() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });

        boolean changed = board.moveLeft();

        assertTrue(changed);
        assertArrayEquals(new int[][]{
                {4, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());
    }

    @Test
    @DisplayName("Board.of throws null error if one row is null")
    void BoardOfNull() { // test Of
        int[][] values = new int[][]{
                {2, 0, 0, 0},
                null,
                {0, 0, 0, 0},
                {0, 0, 0, 8},
        };
        assertThrows(NullPointerException.class, () -> Board.of(values));
        int[][] values2 = new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 8},
        };
        Random random = null;
        assertThrows(NullPointerException.class, () -> Board.of(values2, random));
    }

    @Test
    @DisplayName("Board.of throws illegal argument if one value is illegal")
    void BoardOfIllegalArgument() { // test Of
        int[][] values = new int[][]{
                {2, 0, 0, 0},
                {-1, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 8},
        };
        int[][] values2 = new int[][]{
                {2, 0, 0, 0},
                {3, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 8},
        };
        int[][] values3 = new int[][]{
                {2, 0, 0, 0},
                {6, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 8},
        };
        assertThrows(IllegalArgumentException.class, () -> Board.of(values));
        assertThrows(IllegalArgumentException.class, () -> Board.of(values2));
        assertThrows(IllegalArgumentException.class, () -> Board.of(values3));
    }

    @Test
    @DisplayName("getCell throws IndexOutOfBoundsException for out-of-bounds coordinates")
    void getCellOutOfBoundsThrowsException() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(5, 5));
    }

    @Test
    @DisplayName("setCell validates coordinates and non-null cell, and updates the cell")
    void setCellValidatesArgumentsAndUpdatesCell() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        assertThrows(IndexOutOfBoundsException.class, () -> board.setCell(4, 0, new Cell(4)));
        assertThrows(IndexOutOfBoundsException.class, () -> board.setCell(0, 4, new Cell(4)));
        assertThrows(IndexOutOfBoundsException.class, () -> board.setCell(-1, 0, new Cell(4)));
        assertThrows(IndexOutOfBoundsException.class, () -> board.setCell(0, -1, new Cell(4)));
        assertThrows(IllegalArgumentException.class, () -> board.setCell(2, 2, null));
        board.setCell(1, 1, new Cell(4));
        assertTrue(board.getCell(1, 1).getValue() == 4);
    }

    @Test
    @DisplayName("getEmptyPositions returns all empty cell positions and excludes occupied ones")
    void getEmptyPositionsReturnsAllEmptyCells() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        Set<Board.Position> s = board.getEmptyPositions();
        assertFalse(s.contains(new Board.Position(0, 0)));
        assertFalse(s.contains(new Board.Position(0, 1)));
        assertTrue(s.contains(new Board.Position(0, 2)));
        assertTrue(s.contains(new Board.Position(0, 3)));
        assertTrue(s.contains(new Board.Position(1, 0)));
        assertTrue(s.contains(new Board.Position(1, 1)));
        assertTrue(s.contains(new Board.Position(1, 2)));
        assertTrue(s.contains(new Board.Position(1, 3)));
        assertTrue(s.contains(new Board.Position(2, 0)));
        assertTrue(s.contains(new Board.Position(2, 1)));
        assertTrue(s.contains(new Board.Position(2, 2)));
        assertTrue(s.contains(new Board.Position(2, 3)));
        assertTrue(s.contains(new Board.Position(3, 0)));
        assertTrue(s.contains(new Board.Position(3, 1)));
        assertTrue(s.contains(new Board.Position(3, 2)));
        assertTrue(s.contains(new Board.Position(3, 3)));
    }

    @Test
    @DisplayName("hasEmptyCells returns true when the board contains empty cells")
    void hasEmptyCellsReturnsTrueWhenBoardHasEmptyCells() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        assertTrue(board.hasEmptyCells());
    }

    @Test
    @DisplayName("isFull returns false when the board contains empty cells")
    void isFullReturnsFalseWhenBoardHasEmptyCells() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        assertFalse(board.isFull());
    }

    @Test
    @DisplayName("isFull returns true when the board does not contain empty cells")
    void isFullReturnsFalseWhenBoardDoesNotHaveEmptyCells() {
        Board board = Board.of(new int[][]{
                {2, 2, 2, 2},
                {2, 2, 2, 2},
                {2, 2, 2, 2},
                {2, 2, 2, 2},
        });
        assertTrue(board.isFull());
    }

    @Test
    @DisplayName("getMaxValue returns the largest tile value on the board")
    void getMaxValueReturnsLargestTileValue() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        assertTrue(board.getMaxValue() == 2);
    }

    @Test
    @DisplayName("isWinningBoard returns false when all tiles are below 2048")
    void isWinningBoardReturnsFalseWhenBelowWinningValue() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        assertFalse(board.isWinningBoard());
    }

    @Test
    @DisplayName("isWinningBoard returns true when there is one tile greater or equal to winning value")
    void isWinningBoardReturnsTrueWhenGreater() {
        Board board = Board.of(new int[][]{
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        assertTrue(board.isWinningBoard());

        board = Board.of(new int[][]{
                {4096, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        assertTrue(board.isWinningBoard());
    }

    @Test
    @DisplayName("isLosingBoard returns false when the board has empty cells")
    void isLosingBoardReturnsFalseWhenBoardHasEmptyCells() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        assertFalse(board.isLosingBoard());
    }

    @Test
    @DisplayName("isLosingBoard returns false when the board can merge")
    void isLosingBoardReturnsFalseWhenBoardCanMerge() {
        Board board = Board.of(new int[][]{
                {2, 4, 8, 16},
                {4, 8, 16, 32},
                {8, 16, 32, 128},
                {16, 32, 64, 64},
        });
        assertFalse(board.isLosingBoard());
        board = Board.of(new int[][]{
                {2, 4, 8, 16},
                {4, 8, 16, 32},
                {8, 16, 32, 64},
                {16, 32, 128, 64},
        });
        assertFalse(board.isLosingBoard());
    }

    @Test
    @DisplayName("moving down merges two equal tiles and adds the new tile to the score")
    void moveDownMergesTwoEqualTiles() {
        Board board = Board.of(new int[][]{
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });

        boolean changed = board.moveDown();

        assertTrue(changed);
        assertArrayEquals(new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {4, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());
    }

    @Test
    @DisplayName("moving up merges two equal tiles and adds the new tile to the score")
    void moveUpMergesTwoEqualTiles() {
        Board board = Board.of(new int[][]{
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });

        boolean changed = board.moveUp();

        assertTrue(changed);
        assertArrayEquals(new int[][]{
                {4, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());
    }

    @Test
    @DisplayName("moving right merges two equal tiles and adds the new tile to the score")
    void moveRightMergesTwoEqualTiles() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });

        boolean changed = board.moveRight();

        assertTrue(changed);
        assertArrayEquals(new int[][]{
                {0, 0, 0, 4},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());
    }

    @Test
    @DisplayName("moving left merges two equal tiles and adds the new tile to the score using generic move")
    void moveLeftMergesTwoEqualTilesUsingMove() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });

        boolean changed = board.move(Direction.LEFT);

        assertTrue(changed);
        assertArrayEquals(new int[][]{
                {4, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());
    }

    @Test
    @DisplayName("direction cannot be null is move")
    void directionisNullUsingMove() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });

        assertThrows(NullPointerException.class, () -> board.move(null));
    }

    @Test
    @DisplayName("cannot move up")
    void cannotMoveUp() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });

        boolean changed = board.move(Direction.UP);
        assertFalse(changed);
    }

    @Test
    @DisplayName("cannot move left")
    void cannotMoveLeft() {
        Board board = Board.of(new int[][]{
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });

        boolean changed = board.move(Direction.LEFT);
        assertFalse(changed);
    }

    @Test
    @DisplayName("cannot move down")
    void cannotMoveDown() {
        Board board = Board.of(new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {2, 2, 0, 0},
        });

        boolean changed = board.move(Direction.DOWN);
        assertFalse(changed);
    }

    @Test
    @DisplayName("cannot move right")
    void cannotMoveRight() {
        Board board = Board.of(new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 2},
                {0, 0, 0, 2},
        });

        boolean changed = board.move(Direction.RIGHT);
        assertFalse(changed);
    }

    @Test
    @DisplayName("moving down merges two equal tiles and adds the new tile to the score using generic move")
    void moveDownMergesTwoEqualTilesUsingMove() {
        Board board = Board.of(new int[][]{
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });

        boolean changed = board.move(Direction.DOWN);

        assertTrue(changed);
        assertArrayEquals(new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {4, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());
    }

    @Test
    @DisplayName("moving up merges two equal tiles and adds the new tile to the score using generic move")
    void moveUpMergesTwoEqualTilesUsingMove() {
        Board board = Board.of(new int[][]{
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });

        boolean changed = board.move(Direction.UP);

        assertTrue(changed);
        assertArrayEquals(new int[][]{
                {4, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());
    }

    @Test
    @DisplayName("moving right merges two equal tiles and adds the new tile to the score using generic move")
    void moveRightMergesTwoEqualTilesUsingMove() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });

        boolean changed = board.move(Direction.RIGHT);

        assertTrue(changed);
        assertArrayEquals(new int[][]{
                {0, 0, 0, 4},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());
    }

    @Test
    @DisplayName("addRandomTile adds one 2 or 4 tile when space is available and returns false when full")
    void addRandomTileAddsOneTileOrReturnsFalseWhenFull() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }, new Random(1L));
        assertTrue(board.addRandomTile());
        int new2or4 = 0;
        for(int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (!(i == 0 && (j == 0 || j == 1))) {
                    if (board.getCell(i, j).getValue() == 2 
                        || board.getCell(i, j).getValue() == 4) {
                            new2or4++;
                    }
                }
            }
        }
        assertEquals(new2or4, 1);
        Board board2 = Board.of(new int[][]{
                {2, 4, 8, 16},
                {4, 8, 16, 32},
                {8, 16, 32, 64},
                {16, 32, 64, 128},
        });
        assertFalse(board2.addRandomTile());
    }

    @Test
    @DisplayName("addRandomTile of adding 2 should be around 0.9")
    void addRandomTileRandomFrequency() {
        int[][] empty10array = new int[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                empty10array[i][j] = 0;
            }
        }
        Board board = Board.of(empty10array, new Random(1L));
        for(int i = 0; i < 100; i++) {
            board.addRandomTile();
        }
        int num2 = 0;
        int num4 = 0;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (board.getCell(i, j).getValue() == 2) {
                    num2++;
                }
                else if (board.getCell(i, j).getValue() == 4) {
                    num4++;
                }
                else {
                    assertTrue(false);
                }
            }
        }
        System.err.println(num2 / 100.0);
        assertTrue(0.85 < num2 / 100.0 && num2 / 100.0 < 0.95);
    }

    @Test
    @DisplayName("two boards with the same size, cells, and score are equal")
    void boardsWithSameStateAreEqual() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        Board board2 = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        assertTrue(board.equals(board2));
    }

    @Test
    @DisplayName("equal boards have the same hash code")
    void equalBoardsHaveSameHashCode() {
        Board board1 = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        Board board2 = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        assertTrue(board1.hashCode() == board2.hashCode());
    }

    @Test
    @DisplayName("toString includes score, grid borders, tile values, and blank empty cells")
    void toStringFormatsScoreAndGrid() {
        Board board = Board.of(new int[][]{
                {2, 0},
                {16, 2048},
        });

        String expected = ""
                + "Score: 0\n"
                + "+------+------+\n"
                + "|     2|      |\n"
                + "+------+------+\n"
                + "|    16|  2048|\n"
                + "+------+------+\n";
        assertEquals(expected, board.toString());
    }

    @Test
    @DisplayName("Position.toString formats coordinates as (row, col)")
    void positionToStringFormatsRowAndCol() {
        Board.Position pos = new Board.Position(1, 1);
        assertEquals(pos.toString(), "(1, 1)");
    }

    @Test
    @DisplayName("Board constructor illegal argument")
    void BoardIllegalArgument() {
        Random random = new Random(1L);
        assertThrows(IllegalArgumentException.class, () -> new Board(-1));
        assertThrows(IllegalArgumentException.class, () -> new Board(0));
        assertThrows(IllegalArgumentException.class, () -> new Board(0, random));
        assertThrows(IllegalArgumentException.class, () -> new Board(-1, random));
    }

    @Test
    @DisplayName("Board is null")
    void BoardNull() {
        Random random = null;
        assertThrows(NullPointerException.class, () -> new Board(null));
        assertThrows(NullPointerException.class, () -> new Board(1, random));
    }

    @Test
    @DisplayName("Board size") 
    void boardSize() {
        Board board1 = new Board();
        assertEquals(board1.getSize(), 4);
        Board board2 = new Board(6);
        assertEquals(board2.getSize(), 6);
    }

    @Test
    @DisplayName("copy constructor will create new cells") 
    void boardOther() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        Board board2 = new Board(board);
        board.setCell(1, 1, new Cell(2));
        assertTrue(board2.getCell(1, 1).getValue() == 0);
    }

    @Test
    @DisplayName("Board of of zero is not accepted.") 
    void BoardOfZeroNotAccepted() {
        int[][] values = new int[0][0];
        assertThrows(IllegalArgumentException.class, () -> Board.of(values));
    }

    @Test
    @DisplayName("Board of not a square is not accepted.") 
    void BoardOfNotSquareNotAccepted() {
        assertThrows(IllegalArgumentException.class, () -> Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }));
    }

    @Test
    @DisplayName("add boards that cannot move")
    void boardCannotMove() {
        Board board2 = Board.of(new int[][]{
                {2, 16, 8, 16},
                {4, 8, 16, 32},
                {8, 16, 32, 64},
                {16, 32, 64, 128},
        });
        assertFalse(board2.moveDown());
    }

    @Test
    @DisplayName("move up with a blank")
    void boardUpWithBlank() {
        Board board2 = Board.of(new int[][]{
                {2, 0, 0, 0},
                {2, 0, 0, 0},
                {4, 0, 0, 0},
                {0, 0, 0, 0},
        });
        assertTrue(board2.moveUp());
        assertEquals(board2.getCell(0, 0).getValue(), 4);
    }

    @Test
    @DisplayName("Board after initialization is not null") 
    void BoardIsNotNullAfterInitialization() {
        Board board = new Board(4, new Random(1L));
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                assertNotNull(board.getCell(i, j));
            }
        }
    }

    @Test
    @DisplayName("isLosingBoard returns false when the board has empty cells, also no cells can merge")
    void isLosingBoardReturnsFalseWhenBoardHasEmptyCellsAlsoNoCellCanMerge() {
        Board board = Board.of(new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });
        assertFalse(board.isLosingBoard());
    }

    @Test
    @DisplayName("isLosingBoard returns false when the board can merge addtional")
    void isLosingBoardTrue() {
        Board board = Board.of(new int[][]{
                {2, 4, 8, 16},
                {4, 8, 16, 32},
                {8, 16, 32, 64},
                {16, 32, 64, 128},
        });
        assertTrue(board.isLosingBoard());
    }

    @Test
    @DisplayName("add boards that cannot move additional")
    void boardCannotMoveAddtional() {
        Board board2 = Board.of(new int[][]{
                {2, 16, 8, 16},
                {4, 8, 16, 32},
                {8, 16, 32, 64},
                {16, 32, 64, 128},
        });
        assertFalse(board2.moveUp());
        assertFalse(board2.moveLeft());
        assertFalse(board2.moveRight());
    }

    @Test
    @DisplayName("different boards have different have different hash codes")
    void differentBoardsHaveDifferentHashCodes() {
        Board board = Board.of(new int[][]{
                {2, 16, 8, 16},
                {4, 8, 16, 32},
                {8, 16, 32, 64},
                {16, 32, 64, 128},
        });
        Board board2 = Board.of(new int[][]{
                {2, 16, 8, 16},
                {4, 8, 16, 32},
                {8, 16, 32, 64},
                {16, 32, 64, 256},
        });
        assertNotEquals(board.hashCode(), board2.hashCode());
    }

    @Test
    @DisplayName("boards are not equal to null")
    void boardsDoesNotEqualToNull() {
        Board board = Board.of(new int[][]{
                {2, 16, 8, 16},
                {4, 8, 16, 32},
                {8, 16, 32, 64},
                {16, 32, 64, 128},
        });
        assertNotEquals(board, null);
    }
}
