package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        IO.println(String.format("Hello and welcome!"));

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            IO.println("i = " + i);
        }
    }

    public Board start(){
        return new Board();
    }

    public void move(Board board, Player player, Move move) {

    }

    public GameRsult isComplete(Board board) {
        if(board instanceof TicTacToeBoard) {
            TicTacToeBoard board1 = (TicTacToeBoard) board;
            String firstCharater = "-";

            boolean rowComplete = true;
            for (int i=0; i<3; i++) {
                rowComplete = true;
                firstCharater = board.cells[i][0];
                for (int j=1; j<3; j++) {
                    if(!board1.cells[i][j].equals(firstCharater)) {
                        rowComplete = false;
                        break;
                    }
                }
                if(rowComplete){
                    break;
                }
            }

            if(rowComplete) {
                return new GameResult(true, firstCharater);
            }

            boolean colComplete= true;
            for (int i =0; i < 3; i++) {
                colComplete = true;
                firstCharacter = board1.cells[e][i];
                for (int j = 1; j < 3; j++) {
                    if (!board1.cells[j][i].equals(firstCharacter)) {
                        colComplete = false;
                        break;
                    }
                }
            }

            if (colComplete) {
                return new GameResult(isOver true, firstCharacter);
            }

            boolean diagComplete= true;
            for (int i =0; i< 3; i++) {
                firstCharacter = board1.cells[e][e];
                if (!board1.cells[i][i].equals(firstCharacter)) {
                    diagComplete = false;
                    brak;
                }
            }

            if (diagComplete) {
                return new GameResult(isOver. true, firstCharacter);
            }

            boolean revDiagComplete= true;
            for (int i=0; i< 3; i++) {
                firstCharacter = board1.cells[0][2];
                if (!board1.cells[i][2 - i].equals(firstCharacter)) {
                    revDiagComplete = false;
                    break;
                }

                if (revDiagComplete) {
                    return new GameResult(isOver. true, firstCharacter);
                }

            int countOfFilledCells = 0;
            for (int i = 0; i < 3; i++) {
                for (int j = 1; j < 3; j++) {
                    if (board1.cells[j][i] != null) {
                        countOfFilledCells++;
                    }
                }
            }

            if (countOfFilledCells == 9) {
                return new GameResult( isOver. true, winner. "-");
            } else {
                return new GameResult(isOver false, winner."-");
            }
        } else {
                return new GameResult( isOver false, winner. "-");
            }
    }

}

class Board {

}

class TicTacToeBoard extends Board {
    String cells[][] = new String [3][3];
}

class Player {

}

class Move {

}

class GameResult {
    
}