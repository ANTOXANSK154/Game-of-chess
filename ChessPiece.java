package GameOfChess;

public abstract class ChessPiece { // абстрактный класс для шахматных фигур
    protected String color; // цвет фигуры ("white" или "black")
    protected boolean check = true;  // поле для отслеживания, двигалась ли фигура

    public ChessPiece(String color) {
        this.color = color;
    }

    public abstract String getColor();
    public abstract boolean canMoveToPosition(ChessBoard chessBoard, int line, int column, int toLine, int toColumn);
    public abstract String getSymbol();

    public boolean isCheck() {
        return check;
    }

    public void setCheck(boolean check) {
        this.check = check;
    }
}



