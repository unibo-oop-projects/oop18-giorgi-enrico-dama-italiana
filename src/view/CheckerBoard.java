package view;

import model.CheckerBoardShadow.piecesType;

/**
 * CheckerBoard interface
 * @author gEnrico
 */
public interface CheckerBoard {

	/**
	 * set the piece on the checkerBoard
	 * @param x {@link integer} - row of the checkerBoard
	 * @param y {@link integer} - column of the checkerBoard
	 * @param pt {@link piecesType} - current piece to set on the checkerBoard 
	 */
	void setPieces(int x, int y, piecesType pt);

	/**
	 * reset the Red border paths on all the checkerBoard
	 */
	void resetRedBorder();

	/**
	 * Set the red Border path (where i can move the piece) on position x,y
	 * @param x {@link integer} - row
	 * @param y {@link integer} - column
	 */
	void setBorder(int x,int y);

	void close();
}
