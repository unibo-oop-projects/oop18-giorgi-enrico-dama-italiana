package model;

import java.util.List;
import view.Pair;

/**
 * CheckerBoardShadow interface
 */
public interface CheckerBoardShadow {
	
	/**
	 * @playerName playerWhite= all pieces of white color;
	 * playerBlack= all pieces of black color 
	 */
	public  enum playerName {
		playerWhite , playerBlack
	}
	
	/**
	 * @piecesType WP=WhitePiece BP=BlackPiece WD=WhiteDama BD=BlackDama
	 */
	public enum piecesType {
		WP,BP,WD,BD,E;
	}
	
	/**
	 * 
	 * @param x of the piece
	 * @param y of the piece
	 * @return the type of the piece at the coordinates (x,y) could be WP,WD,BP,BD
	 */
	piecesType getType (int x, int y);
	
	/**
	 * 
	 * @param x of the piece
	 * @param y of the piece
	 * @param pt set the piece (WD, WP, BD, BP) at the coordinates (x,y)
	 * @return
	 */
	piecesType setType (int x, int y, piecesType pt);
	
	/**
	 * 
	 * @param x coordinate of the piece selected
	 * @param y coordinate of the piece selected
	 * @param availableRedpath List of the red Path based on the piece selected
	 */
	void selectItem(int x,int y, List<Pair<Integer,Integer>> availableRedpath );
	
	/**
	 * 
	 * @return true if the player has selected a piece
	 */
	boolean isSelected();
	
	/**
	 * reset of the piece selected
	 */
	void unselectItem();
	
	/**
	 * 
	 * @param p list of the red Paths available
	 * @return list of the red Paths available
	 */
	List<Pair<Integer, Integer>> RedPathCoordinates(List<Pair<Integer,Integer>> p);
	
	/**
	 * 
	 * @return the current player color (playerWhite, playerBlack)
	 */
	playerName getPlayerColor();
	
	/**
	 * move the piece through the checkerBoard for these moves:
	 * 1)eat a piece an became a Dama
	 * 2)move one position (without eat), and become a Dama
	 * 3)eat a piece and don't become a Dama
	 * 4)move one position (without eat),and  don't become a Dama
	 * @param x coordinate of the checkerBoard
	 * @param y coordinate of the checkerBoard
	 */
	void movePiece(int x, int y );
	
	/**
	 * coordinates of the piece that had to be eaten
	 * @param x coordinate of the piece selected
	 * @param y coordinate of the piece selected
	 */
	void getEatPiece(int x, int y);
	
	/**
	 * @return return the coordinates of the piece that can eat again, after the first time he eat
	 */
	Pair<Integer, Integer> getMustEatPiece();
	
	/**
	 * set the Dama at the position(x,y)
	 * @param x coordinate
	 * @param y coordinate
	 */
	void setDama(int x, int y) ;
	
	/**
	 * this method is used only to guarantee the first piece of every game is a WhitePiece WP
	 * @param t the current piece
	 * @return
	 */
	int getPlayerTurn(piecesType t);
	
	/**
	 * check who is the winner: playerBlack or playerWhite
	 */
	void Winner();
	
}
