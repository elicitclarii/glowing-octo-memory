package chess.figures;

import chess.enums.ChessColor;
import chess.enums.LocationX;
import chess.enums.PieceType;
import chess.exceptions.InvalidMoveException;
import chess.interfaces.IntBishop;

// extends: Queen IS a Rook (inherits the straight-line rule from Rook.moveTo)
// implements: Queen also promises the bishop-style diagonal rule from IntBishop
// by extending IntFigure
public class Queen extends Rook implements IntBishop {

    public Queen() {
        super();
        setPieceType(PieceType.QUEEN);
    }

    public Queen(ChessColor color, LocationX column, int row) {
        super(color, column, row);
        // the chain went Queen -> Rook -> Figure, and Rook set the type to ROOK, so overwrite it
        setPieceType(PieceType.QUEEN);
    }


        //Bishop behavior re-coded because only one parent class can be inherited 
        // Bishop moves diagonally -> column distance and row distance must be equal
        // Make sure it is not staying in the same position
        @Override
        public Boolean canMoveTo(LocationX x, int y) {
            int columnDifference = Math.abs(x.ordinal() - this.column.ordinal());
            int rowDifference = Math.abs(y - this.row);

            if (!(columnDifference > 0 && columnDifference == rowDifference)) {
                throw new InvalidMoveException("This placement is not valid");
            }

            //cannot move to same spot
            if (x == this.column && y == this.row){
                return false;
            }
            
            return true;
        }


    // try Rook's rule first, and only if it throws, try the bishop rule
    // if the diagonal rule fails too, its exception leaves this method and reaches the catch in Run
    @Override
    public Boolean moveTo(LocationX newX, int newY) {
        try {
            return super.moveTo(newX, newY);
        } catch (InvalidMoveException e) {
            return moveToBishop(newX, newY);
        }
    }

    @Override
    public String toString() {
        return "Queen";
    }
}