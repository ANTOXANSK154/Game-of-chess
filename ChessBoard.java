package GameOfChess;

public class ChessBoard { // класс "Шахматная доска"
    public ChessPiece[][] board = new ChessPiece[8][8]; // двумерный массив для хранения шахматных фигур на доске
    String nowPlayer; // текущий игрок

    public ChessBoard(String nowPlayer) {
        this.nowPlayer = nowPlayer;
    }

    public String nowPlayerColor() { // метод для получения текущего игрока
        return this.nowPlayer; //
    }

    public boolean moveToPosition(int startLine, int startColumn, int endLine, int endColumn) {
        if (checkPos(startLine) && checkPos(startColumn)) {

            // Проверяем, что на начальной клетке есть фигура
            if (board[startLine][startColumn] == null) return false;

            if (!nowPlayer.equals(board[startLine][startColumn].getColor())) return false;

            if (board[startLine][startColumn].canMoveToPosition(this, startLine, startColumn, endLine, endColumn)) {

                // После успешного хода устанавливаем check = false, если это первый ход фигуры
                if (board[startLine][startColumn].isCheck()) {
                    board[startLine][startColumn].setCheck(false);
                }

                // Фигура на целевой клетке будет "съедена" автоматически,
                // так как мы просто перезаписываем ссылку
                board[endLine][endColumn] = board[startLine][startColumn];
                board[startLine][startColumn] = null;
                this.nowPlayer = this.nowPlayerColor().equals("White") ? "Black" : "White";

                return true;
            } else return false;
        } else return false;
    }

    public void printBoard() {  //print board in console
        System.out.println("Turn " + nowPlayer);
        System.out.println();
        System.out.println("Player 2(Black)");
        System.out.println();
        System.out.println("\t0\t1\t2\t3\t4\t5\t6\t7");

        for (int i = 7; i > -1; i--) {
            System.out.print(i + "\t");
            for (int j = 0; j < 8; j++) {
                if (board[i][j] == null) {
                    System.out.print(".." + "\t");
                } else {
                    System.out.print(board[i][j].getSymbol() + board[i][j].getColor().substring(0, 1).toLowerCase() + "\t");
                }
            }
            System.out.println();
            System.out.println();
        }
        System.out.println("Player 1(White)");
    }

    public boolean checkPos(int pos) {
        return pos >= 0 && pos <= 7;
    }

    public boolean castling0() {
        return false;
    }

    public boolean castling7() {
        return false;
    }
}
