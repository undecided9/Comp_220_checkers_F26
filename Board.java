public class Board {
    final int boardSize = 8;

    private Piece[][] board = new Piece[boardSize][boardSize];

    public Board() {
        this.board = board;
    }

    //black (boolean false) forward is row - 1
    //white (boolean true) forward is row + 1
    public void Move(int pieceRow, int pieceCol, boolean curTeam) {


        pieceRow -= 1;

        pieceCol -= 1;
        //normalizes the boards piece locations 
        //checks if piece is present location
        if (!this.hasPiece(pieceRow, pieceCol)) {
            throw new NullPointerException("there is no piece at the selected location");
        }

        //checks if piece is of the same team 
        if (board[pieceRow][pieceCol].getTeam() != curTeam) {
            throw new IllegalArgumentException("You cannot move the opposing players piece");
        }

        //white team move operation 
        
        if(board[pieceRow][pieceCol].getTeam()){
            
            //move operation of man
            if(!board[pieceRow][pieceCol].getTitle()){
                if(this.hasPiece(pieceRow + 1,pieceCol + 1) || board[pieceRow + 1][pieceCol + 1].getTeam() == curTeam){

                }
            }
            
            //piece operation when king
            if(board[pieceRow][pieceCol].getTitle()){

            }
        }
        
        //black team move operation
        else{

            

            //move operation of man
            if (!board[pieceRow][pieceCol].getTitle()) {
                    
                    

            }

            //piece operation when king
            if (board[pieceRow][pieceCol].getTitle()) {

            }
            
        }
    }

    //turns a man piece that reaches the back rank into a king
    public void promote() {
        for (int col = 0; col < board[0].length; col++) {

            if (!board[0][col].getTeam() && !board[0][col].getTitle()) {
                board[0][col].setTitle(true);
            }

            if (board[7][col].getTeam() && !board[7][col].getTitle()) {
                board[7][col].setTitle(true);
            }
        }

    }


    //prints the board to the command window
    public void printBoard() {


        for (int row = 0; row < board.length; row++) {

            StringBuilder strBoard = new StringBuilder();
            strBoard.append(row + 1).append("|");

            for (int col = 0; col < board[0].length; col++) {

                if (board[row][col] == null) {
                    strBoard.append(" ");
                } else if (board[row][col].getTeam() && !board[row][col].getTitle()) {
                    strBoard.append("w");
                } else if (board[row][col].getTeam() && board[row][col].getTitle()) {
                    strBoard.append("W");
                } else if (!board[row][col].getTeam() && !board[row][col].getTitle()) {
                    strBoard.append("b");
                } else if (!board[row][col].getTeam() && board[row][col].getTitle()) {
                    strBoard.append("B");
                }

            }
            System.out.println(strBoard.toString());
        }
        StringBuilder colLabels = new StringBuilder();
        colLabels.append(" |");

        for (int col = 0; col < board[0].length; col++) {
            colLabels.append(col + 1);
        }
        System.out.println(colLabels.toString());

    }

    //deletes a piece from the board (set position = null)
    public void removePiece(int row, int col) {
        this.board[row][col] = null;

    }

    //returns true when there are no pieces remaining of the opponent 
    public boolean hasWon(boolean curTeam) {

        //walks through matrix by row
        for (Piece[] row : this.board) {

            //walks through row by piece
            for (Piece piece : row) {

                //if the current piece is not null, check if the current team 
                //equals the checked pieces team 
                //return false if not equal  
                if (piece != null) {
                    if (piece.getTeam() != curTeam) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    //returns true when a location on the board has a piece
    public boolean hasPiece(int row, int col) {

        if (row > 8 || col > 8 || row < 1 || col < 1) {
            throw new IndexOutOfBoundsException("Board location does not exist.");
        } else if (((row % 2) + (col % 2)) % 2 != 1) {
            throw new IndexOutOfBoundsException("A piece will not exist here.");
        }


        return board[row][col] != null;


    }

    //sets the board to the starting position
    //hard coded because setBoard is not going to be altered 
    public void setBoard() {

        //white team

        board[0][1] = new Piece(true, false);

        board[0][3] = new Piece(true, false);

        board[0][5] = new Piece(true, false);

        board[0][7] = new Piece(true, false);

        board[1][0] = new Piece(true, false);

        board[1][2] = new Piece(true, false);

        board[1][4] = new Piece(true, false);

        board[1][6] = new Piece(true, false);

        board[2][1] = new Piece(true, false);

        board[2][3] = new Piece(true, false);

        board[2][5] = new Piece(true, false);

        board[2][7] = new Piece(true, false);

        //black team 

        board[5][0] = new Piece(false, false);

        board[5][2] = new Piece(false, false);

        board[5][4] = new Piece(false, false);

        board[5][6] = new Piece(false, false);

        board[6][1] = new Piece(false, false);

        board[6][3] = new Piece(false, false);

        board[6][5] = new Piece(false, false);

        board[6][7] = new Piece(false, false);

        board[7][0] = new Piece(false, false);

        board[7][2] = new Piece(false, false);

        board[7][4] = new Piece(false, false);

        board[7][6] = new Piece(false, false);
    }
}