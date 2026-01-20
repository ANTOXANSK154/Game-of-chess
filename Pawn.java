package GameOfChess;

public class Pawn extends ChessPiece {

    public Pawn(String color) {
        super(color);
    }

    @Override
    public String getColor() {
        return color;
    }

    @Override
    public String getSymbol() {
        return "P";
    }

    @Override
    public boolean canMoveToPosition(ChessBoard chessBoard, int line, int column,
                                     int toLine, int toColumn) {
        // Проверка базовых условий
        if (!isMoveValid(chessBoard, line, column, toLine, toColumn)) {
            return false;
        }

        int direction = color.equals("White") ? 1 : -1;

        // 1. Обычный ход вперед на 1 клетку
        if (column == toColumn && toLine == line + direction) {
            // Клетка должна быть пуста
            return chessBoard.board[toLine][toColumn] == null;
        }

        // 2. Первый ход на 2 клетки вперед
        if (column == toColumn && toLine == line + 2 * direction) {
            // Проверяем, что это первый ход пешки
            boolean isStartingPosition = (color.equals("White") && line == 1) ||
                    (color.equals("Black") && line == 6);
            if (!isStartingPosition) return false;

            // Проверяем, что обе клетки свободны
            return chessBoard.board[line + direction][column] == null &&
                    chessBoard.board[toLine][toColumn] == null;
        }

        // 3. Взятие фигуры по диагонали
        if (Math.abs(toColumn - column) == 1 && toLine == line + direction) {
            // На целевой клетке должна стоять фигура противника
            ChessPiece target = chessBoard.board[toLine][toColumn];
            return target != null && !target.getColor().equals(this.color);
        }

        return false;
    }

    private boolean isMoveValid(ChessBoard chessBoard, int line, int column,
                                int toLine, int toColumn) {
        if (!isWithinBoard(toLine, toColumn)) return false;
        if (line == toLine && column == toColumn) return false;
        return true;
    }

    private boolean isWithinBoard(int line, int column) {
        return line >= 0 && line <= 7 && column >= 0 && column <= 7;
    }
}
