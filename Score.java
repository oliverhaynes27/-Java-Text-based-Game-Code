package org.uob.a1;

public class Score {
    private int startingScore;
    private int currentScore = 0;
    private int roomsVisited = 0;
    private int puzzlesSolved = 0;
    private final int PUZZLE_VALUE = 10;

/* Constructor Method below:
- Intger startingScore is passed as an argument
- Making sure that startingScore is up-to-date and is used as a class variable
- Setting the player's current score to be equal to their starting score (Which will be 0)
*/

    public Score(int startingScore)
    {
        this.startingScore = startingScore;
        currentScore = startingScore;
    }

/* visitRoom Method below:
- Incremented the roomsVisited integer by 1, as the player has visited a room
*/

    public void visitRoom()
    {
        this.roomsVisited = roomsVisited + 1;
    }

/* solvePuzzle Method below:
- Incremented the puzzlesSolved integer by 1, as the player has solved a puzzle
*/

    public void solvePuzzle()
    {
        this.puzzlesSolved = puzzlesSolved + 1;
    }

/* getScore Method below:
- Defining the finalScore integer to be the sum of the rooms visited, subtracted from the starting score, and the product of solved puzzles and each puzzle's value (All being 10)
- Returning the player's final score, which can be used to display the player's score, when the method is called upon
*/

    public double getScore()
    {
        int finalScore = (startingScore - roomsVisited) + (puzzlesSolved * PUZZLE_VALUE);
        return finalScore;
    }
}