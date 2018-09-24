package view;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.*;
import model.CheckerBoardShadow.piecesType;

public class DamaBox extends JButton {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1359251019723175129L;

	public DamaBox() {
		//richiama costruttore JButton
		super();
	}
/**
 * retrieve the img of the piece
 * @param  type of piece : blackpiece, whitepiece, blackDama, whiteDama, Empty
 */
	public void SetPiece(piecesType type) {

		if(type==piecesType.PB)
		{
			resize("src/img/pedinaBianca.png");
		}
		else if(type==piecesType.PN){
			resize("src/img/pedinaNera.png");	
		}
		else if(type==piecesType.DB){
			resize("src/img/damaBianca.png");	
		}
		else if(type==piecesType.DN){
			resize("src/img/damaNera.png");
		}else {
			this.setIcon(null);
		}


	}
/**
 * 
 * @param obj resize the img of the piece to adpat it on the checkerBoard
 */
	private void resize(String obj) {
		// TODO Auto-generated method stub
		ImageIcon icon = new ImageIcon(obj);
		Image img = icon.getImage();
		Image newimg = img.getScaledInstance(100, 100,  java.awt.Image.SCALE_SMOOTH);
		this.setIcon(new ImageIcon(newimg));
	}



}
