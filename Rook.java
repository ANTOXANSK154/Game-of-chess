package GameOfChess;

public class Rook extends ChessPiece { // класс Ладья, наследующийся от ChessPiece

    public Rook(String color) {
        super(color);
    }

    @Override
    public String getColor() {
        return color;
    }

    @Override
    public String getSymbol() {
        return "R";
    }

    @Override
    public boolean canMoveToPosition(ChessBoard chessBoard, int line, int column, int toLine, int toColumn) {
        if (!isMoveValid(chessBoard, line, column, toLine, toColumn)) {
            return false;
        }

        // Проверяем, что ход по прямой
        boolean isVertical = (column == toColumn) && (line != toLine);
        boolean isHorizontal = (line == toLine) && (column != toColumn);

        if (!isVertical && !isHorizontal) {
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
        return line >= 0 && line <= 7 && column >= 0 && column <= 7; // Проверка, что координаты внутри доски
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