# Lab report: Testing and Debugging 2048

Team members: Yue Jiang 

## 1. Metrics

Fill in one row per stage. Use the figures for `Cell` and `Board` (the reports exclude `MainCLI`).

| Stage (tag) | Tests (passing / total) | Cell: instr. / branch coverage | Board: instr. / branch coverage | Cell: mutation score | Board: mutation score |
|---|---|---|---|---|---|
| Baseline (`tests-v1`) | 41/50 | 96% | 87% | n/a | n/a |
| After improving coverage (`tests-v2`) | 47/56 | 99% | 93% | n/a | n/a |
| After fixing bugs (`fixed`) | 56/56 | 99% | 93% | 82% | 88% |
| Final (`final`) | 67/67 | 99% | 96% | 94% | 95% |

## 2. Bugs found

| Issue | Summary | Class and method | Found by (test) | Hardest part of locating it |
|---|---|---|---|---|
| #1 | Cell does not throw IllegalArgumentException for value not power of 2 | Cell.Cell | cellValueBePowerOfTwo | Need to extract the meaning from the comment and find out that the bound is too loose. |
| #2 | addRandomTile does not give a frequency of 0.9 for number 2 | Board.addRandomTile | addRandomTileRandomFrequency | Need to execute multiple times of the method to find the bug. |
| #3 | The size of the board should be positive. It cannot be zero. | Board.Board | BoardIllegalArgument | Need to extract the meaning from the comment and find out that the bound is too loose. |
| #4 | Changes from board2 will reflect board. | Board.Board | boardOther | Need to read from the code to find out it is performing shallow copy. |
| #5 | The score added from moving right is incorrect. | Board.moveRight | moveRightMergesTwoEqualTiles | Need to test all directions otherwise the bugs does not appear |
| #6 | Boards with the same value returns different hash code. | Board.hashCode | equalBoardsHaveSameHashCode | Need to test the property of the function. |
| #7 | Claiming lost when players still can move. | Board.isLosingBoard | isLosingBoardReturnsFalseWhenBoardCanMerge | Need to test the edge cases to find that the code does not consider the last row. |
| #8 | Performing moveDown() will change the Board upside down. | Board.moveDown | boardCannotMove | need a board that has two or four numbers in a column not empty to find the bug. |
| #9 | Perform MoveUp() will sum for the merged cell, violating the rules. | Board.moveUp | boardUpWithBlank | Need to test according to the rules. |

## 3. Surviving mutants

| Class | Line | Mutation (as reported by PIT) | Killed by a new test, or equivalent? | Explanation |
|---|---|---|---|---|
| Cell | 43 | changed conditional boundary → SURVIVED | Equivalent | Because this loop wants to detect a number whether is a power of 2. 2 can survive the loop. Also 2 don't need to be tested. |
| Cell | 102 | changed conditional boundary → SURVIVED | Equivalent | Because we only need to keep 2^30 away, so changing the boundary can also keep 2^30 away. |
| Cell | 116 | negated conditional → SURVIVED | Killed by a new test `differentCellAreNotEqual` | If negated, two cells with different value are the same, thus killed.  |
| Cell | 120 | replaced boolean return with true for cn/edu/gtiit/game2048/Cell::equals → NO_COVERAGE | Killed by `cellIsDifferentToNull` | By adding test that a cell is not equal to null, then killed. |
| Cell | 123 | replaced boolean return with true for cn/edu/gtiit/game2048/Cell::equals → SURVIVED | Killed by a new test `differentCellAreNotEqual` | If negated, two cells with different value are the same, thus killed. |
| Cell | 133 | replaced int return with 0 for cn/edu/gtiit/game2048/Cell::hashCode → SURVIVED | Killed by a new test `differentCellDifferentHashCode` | If return 0, two different have the same hash code, thus killed. |
| Board | 109, 110 | negated conditional → SURVIVED | Killed by a new test `BoardIsNotNullAfterInitialization` | By detecting whether it is null after initization. The negated condition, which does not initialize, will be killed immediately. |
| Board | 221, 235 | removed call to cn/edu/gtiit/game2048/Board::validatePosition → SURVIVED,  | Equivalent | With validation or not, it will return indexoutofbounderror. Thus equivalent. |
| Board | 248 | changed conditional boundary → SURVIVED | Equivalent | With validation or not, it will return indexoutofbounderror. Thus equivalent. |
| Board | 337 | negated conditional → KILLED | Killed by test `isLosingBoardReturnsFalseWhenBoardHasEmptyCellsAlsoNoCellCanMerge` | The existing test can merge. So adding a new test that cannot merge will kill it. |
| Board | 340, 344, 348, 353 | changed conditional boundary → SURVIVED negated conditional → SURVIVED negated conditional → SURVIVED replaced boolean return with false for cn/edu/gtiit/game2048/Board::isLosingBoard → NO_COVERAGE | Killed by new test `isLosingBoardTrue` | Adding a test that is losing, so always return false are killed. |
| Board | 432, 478, 526, 572 | changed conditional boundary → SURVIVED | equivalent | We only write the first `size` number of merged back to the grid. So adding more empty to grid will not be affected.  |
| Board | 440, 486, 534 | replaced boolean return with true for cn/edu/gtiit/game2048/Board::moveUp → SURVIVED | Killed by new test `boardCannotMoveAddtional` | Adding cases that cannot move from up, left and right will kill it. |
| Board | 635 | replaced int return with 0 for cn/edu/gtiit/game2048/Board::hashCode → SURVIVED | Killed by new test `differentBoardsHaveDifferentHashCodes` | By adding false case will kill it. |
| Board | 617 | replaced boolean return with false for cn/edu/gtiit/game2048/Board::equals → NO_COVERAGE | Equivalence | The comparison will also return true for board comparing to itself |
| Board | 620 | replaced boolean return with true for cn/edu/gtiit/game2048/Board::equals → NO_COVERAGE | Killed by new test `boardsDoesNotEqualToNull` | Compare board to null will return false thus killing it. |
| Board | 598 | removed call to java/util/List::sort → SURVIVED | Equivalence | Only used for ensuring the same result for testing. Equivalent for normal running. |


## 4. Reflection

Answer briefly.

1. Which bugs did your first test suite (`tests-v1`) find, and which ones did you find only later? What made
   the difference?  
   #1-#7. These are the bugs that can be discovered from simple cases and does not satisfy the conditions defined in JavaDoc. #8-#9 requires a more complex case or need to find through the general rule.

2. Did any bug survive a test suite with high coverage? Why could the suite execute the faulty code without
   failing?  
   #9. Because the bug satisfy the postconditions. It does return True for changes. But it does NOT satisfy the rules.

3. Which bug was hardest to debug? How did the debugger help (or not)?  
   #8 is the hardest to debug. Because it only return fails for the example I retried. I tried with output with SysOut and debug with debug mode. (mvn test -X) so I can read the outputs that I print. 

4. Which kinds of tests or test-design techniques would you use first next time?
   I believe the coverage tools. Because the coverage tools can cover most of the bug by executing through it with correct or incorrect answer. And it has a concrete goal to improve.
