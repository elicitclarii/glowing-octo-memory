import java.util.HashSet;
import java.util.Set;
import chess.board.ChessBoard;
import chess.enums.*;
import chess.exceptions.*;
import chess.figures.*;

public class ChessController {
    private Set<String> usedPieces;
    private Figure currentPiece;

    public ChessController() {
        this.usedPieces = new HashSet<>();
        this.currentPiece = null;
    }

    public boolean isValidColor(String c) {
        if (c == null){
            return false;
        }
        String color = c.trim();
        return color.equalsIgnoreCase("White") || color.equalsIgnoreCase("Black");
    }

    // Validates column is enum type LocationX
    public static boolean isValidColumn(String colStr) {
        if (input == null) {
            return false;
        }
        try {
            LocationX.valueOf(input.trim().toUpperCase());
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    // Validates row ("1"-"8") with NumberFormatException handling
    public boolean isValidRow(String rowStr) {
        if (rowStr == null){
            return false;
        }try {
            int r = Integer.parseInt(rowStr.trim());
            return r >= 1 && r <= 8;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public boolean isPieceUsed(String name) {
        if (name == null){
            return false;
        }
        return usedPieces.contains(name.trim().toLowerCase());
    }

    public void markPieceUsed(String name) {
        if (name != null) {
            usedPieces.add(name.trim().toLowerCase());
        }
    }


    // Initial placement & Option b -> Place a new piece after clearing the board
    public String placeNewPiece(String pieceName, String color, String colStr, String rowStr) {
        if (isPieceUsed(pieceName)) {
            return "Error: " + pieceName + " has already been used.";
        }
        if (!isValidColor(color)) {
            return "Error: Invalid color. Choose White or Black.";
        }
        if (!isValidColumn(colStr) || !isValidRow(rowStr)) {
            return "Error: Column coordinates must be (a-h). Row coordinates must be (1-8).";
        }

        LocationX col = LocationX.valueOf(colStr.trim().toLowerCase());
        int row = Integer.parseInt(rowStr.trim());
        String inColor = color.trim();

        switch (pieceName.trim().toLowerCase()) {
            case "king":   
                currentPiece = new King(inColor, col, row); 
                break;
            case "queen":  
                currentPiece = new Queen(inColor, col, row);
                break;
            case "rook":   
                currentPiece = new Rook(inColor, col, row); 
                break;
            case "bishop": 
                currentPiece = new Bishop(inColor, col, row); 
                break;
            case "knight": 
                currentPiece = new Knight(inColor, col, row); 
                break;
            case "pawn":   
                currentPiece = new Pawn(inColor, col, row); 
                break;
            default:       
                return "Error: Unknown piece type.";
        }

        markPieceUsed(pieceName);
        return "SUCCESS";
    }

    // Option (a): Move current piece to a new target position
    public String moveCurrentPiece(String targetColStr, String targetRowStr) {
        if (currentPiece == null) {
            return "Error: No piece is currently on the board.";
        }
        if (!isValidCol(targetColStr) || !isValidRow(targetRowStr)) {
            return "Error: Target coordinates must be Column (a-h) and Row (1-8).";
        }

        LocationX col = LocationX.valueOf(targetColStr.trim().toLowerCase());
        int targetRow = Integer.parseInt(targetRowStr.trim());

        if (currentPiece.canMoveTo(targetCol, targetRow)) {
            currentPiece.moveTo(targetCol, targetRow);
            return "SUCCESS";
        } else {
            return "Invalid move for " + currentPiece.getName() + " to " + targetCol + targetRow + ".";
        }
    }

    // Option (b) helper: Clear active piece before placing a new one
    public void clearBoardState() {
        this.currentPiece = null;
    }

    // Option (c): Terminate game
    public void terminateGame() {
        System.exit(0);
    }

    public Figure getCurrentPiece() {
        return currentPiece;
    }
}
