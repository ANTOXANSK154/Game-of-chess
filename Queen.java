package GameOfChess;

public class Queen extends ChessPiece {

    public Queen(String color) {
        super(color);
    }

    @Override
    public String getColor() {
        return color;
    }

    @Override
    public String getSymbol() {
        return "Q";
    }

    @Override
    public boolean canMoveToPosition(ChessBoard chessBoard, int line, int column,
                                     int toLine, int toColumn) {
        if (!isMoveValid(chessBoard, line, column, toLine, toColumn)) {
            return false;
        }

        // Ферзь ходит как ладья ИЛИ как слон
        boolean isRookMove = (column == toColumn && line != toLine) ||
                (line == toLine && column != toColumn);
        boolean isBishopMove = Math.abs(toLine - line) == Math.abs(toColumn - column);

        if (!isRookMove && !isBishopMove) {
            return false;
        }

        // Проверяем, свободен ли путь
        if (!isPathClear(chessBoard, line, column, toLine, toColumn)) {
            return false;
        }

        return true;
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

    private boolean isPathClear(ChessBoard chessBoard, int line, int column,
                                int toLine, int toColumn) {
        int stepLine = Integer.compare(toLine, line);
        int stepColumn = Integer.compare(toColumn, column);

        // Проверяем все промежуточные клетки
        int currentLine = line + stepLine;
        int currentColumn = column + stepColumn;

        while (currentLine != toLine || currentColumn != toColumn) {
            if (chessBoard.board[currentLine][currentColumn] != null) {
                return false;
            }
            currentLine += stepLine;
            currentColumn += stepColumn;
        }

        return true;
    }
}