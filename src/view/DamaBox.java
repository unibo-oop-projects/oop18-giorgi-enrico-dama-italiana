package view;

import model.CheckerBoardShadow.piecesType;

/**
 * DamaBox interface
 * @author gEnrico
 */
public interface DamaBox {

	/**
	 * this method associate the piece (WP,WD,BD,BP) with the image on the checkerBoard
	 * @param {@link piecesType} type of the piece
	 */
	void SetPiece(piecesType type);

	/**
	 * this method resize the images to fit into the checkerBoard
	 * @param {@link String} path of the images
	 */
	void resize(String path);

}
