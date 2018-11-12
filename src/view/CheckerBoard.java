package view;

import model.CheckerBoardShadow.piecesType;

/**
 * CheckerBoard interface
 */
public interface CheckerBoard {

	/**
	 * set the piece on the checkerBoard
	 * @param x - row of the checkerBoard
	 * @param y - column of the checkerBoard
	 * @param pt - current piece to set on the checkerBoard 
	 */
	void setPieces(int x, int y, piecesType pt);

	/**
	 * reset the Red border paths on all the checkerBoard
	 */
	void resetRedBorder();

	/**
	 * Set the red Border path (where i can move the piece) on position x,y
	 * @param x - row
	 * @param y - column
	 */
	void setBorder(int x,int y);

	void close();
}
