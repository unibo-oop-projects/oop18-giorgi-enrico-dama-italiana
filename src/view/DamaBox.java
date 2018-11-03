package view;

import model.CheckerBoardShadow.piecesType;

/**
 * DamaBox interface
 */
public interface DamaBox {

	/**
	 * this method associate the piece (WP,WD,BD,BP) with the image on the checkerBoard
	 * @param type of the piece
	 */
	void SetPiece(piecesType type);

	/**
	 * this method resize the images to fit into the checkerBoard
	 * @param path of the images
	 */
	void resize(String path);

}
