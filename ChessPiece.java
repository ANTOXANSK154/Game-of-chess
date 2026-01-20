package GameOfChess;

public abstract class ChessPiece {
    protected String color;
    protected boolean check = true;  // поле для отслеживания, двигалась ли фигура

    public ChessPiece(String color) {
        this.color = color;
    }

    public abstract String getColor();
    public abstract boolean canMoveToPosition(ChessBoard chessBoard, int line, int column,
                                              int toLine, int toColumn);
    public abstract String getSymbol();

    /**
     * Возвращает значение поля check
     * true - фигура не двигалась, false - фигура двигалась
     */
    public boolean isCheck() {
        return check;
    }

    /**
     * Устанавливает значение поля check
     * @param check новое значение поля
     */
    public void setCheck(boolean check) {
        this.check = check;
    }
}



