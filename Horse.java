package GameOfChess;

public class Horse extends ChessPiece {

    public Horse(String color) {
        super(color);
    }

    @Override
    public String getColor() {
        return color;
    }

    @Override
    public String getSymbol() {
        return "H";
    }

    @Override
    public boolean canMoveToPosition(ChessBoard chessBoard, int line, int column,
                                     int toLine, int toColumn) {
        if (!isMoveValid(chessBoard, line, column, toLine, toColumn)) {
            return false;
        }

        // Конь ходит буквой Г
        int deltaLine = Math.abs(toLine - line);
        int deltaColumn = Math.abs(toColumn - column);

        return (deltaLine == 2 && deltaColumn == 1) ||
                (deltaLine == 1 && deltaColumn == 2);
        // Конь МОЖЕТ перепрыгивать через фигуры, поэтому не проверяем путь
    }

    private boolean isMoveValid(ChessBoard chessBoard, int line, int column,
                                int toLine, int toColumn) {
        if (!isWithinBoard(toLine, toColumn)) return false;
        if (line == toLine && column == toColumn) return false;

        // Нельзя вставать на клетку со своей фигурой
        ChessPiece target = chessBoard.board[toLine][toColumn];
        if (target != null && target.getColor().equals(this.color)) {
            return false;
        }

        return true;
    }

    private boolean isWithinBoard(int line, int column) {
        return line >= 0 && line <= 7 && column >= 0 && column <= 7;
    }
}