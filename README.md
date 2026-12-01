# glowing-octo-memory

Working from Lab 4 files
- updated Bishop *public class Bishop extends IntFigure implements IntBishop{* to inherit IntFigure based on constraints
- IntBishop updated method to canMoveTo(LocationX x, int y)
- added Bishop logic to Queen and omitted previous Bishop logic
      - updated moveToBishop(LocationX x, int y) to public Boolean canMoveTo(LocationX x, int y) and added *if (x == this.column && y == this.row){ return false;}*
      - updated moveTo method to match canMoveTo name in King and added *if (x == this.column && y == this.row){ return false;}*
      - updated moveTo method to match canMoveTo name in Knight and added *if (x == this.column && y == this.row){ return false;}*
      - updated moveTo method to match canMoveTo name in Pawn and added *if (x == this.column && y == this.row){ return false;}*
      - updated moveTo method to match canMoveTo name in Queen and added *if (x == this.column && y == this.row){ return false;}*
      - updated moveTo method to match canMoveTo name in Rook and added *if (x == this.column && y == this.row){ return false;}*
- added to Figure the movement logic:
   //update the piece's internal x and y coordinates once a move is validated
    protected void moveTo(LocationX x, int y) {
        if(this.canMoveto(x,y)){
            this.column = x;
            this.row = y;
        }
    }
- DANNY!! - movement logic is already pretty close to how it was implemented in lab 2 so I did not modify it the way the constraints were telling us to
- 
  
