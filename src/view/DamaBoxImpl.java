package view;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import model.CheckerBoardShadow.piecesType;
import java.awt.*;

/**
 * implementation of {@link DamaBox} interface.
 * @author gEnrico
 *
 */
public class DamaBoxImpl extends JButton implements DamaBox {

	
	private static final long serialVersionUID = -1359251019723175129L;
    /**
     * Constructor
     */
	public DamaBoxImpl() 
	{
		//recall the constructor JButton
		super();
	}
	/**
	 * retrieve the img of the piece
	 * @param  type of piece : whitePiece, blackPiece,  whiteDama, blackDama, Empty
	 */
	public void SetPiece(piecesType type) 
	{

		if(type==piecesType.WP)
		{
			resize("res/img/whitePiece.png");
		}
		else if(type==piecesType.BP){
			resize("res/img/blackPiece.png");	
		}
		else if(type==piecesType.WD){
			resize("res/img/whiteDama.png");	
		}
		else if(type==piecesType.BD){
			resize("res/img/blackDama.png");
		}else {
			this.setIcon(null);
		}

	}

	/**
	 * 
	 * @param path resize the img of the piece to adapt it on the checkerBoard
	 */
	public void resize(String path) 
	{
		ImageIcon icon = new ImageIcon(path);
		Image img = icon.getImage();
		Image newimg = img.getScaledInstance(100, 100,  java.awt.Image.SCALE_SMOOTH);
		this.setIcon(new ImageIcon(newimg));
	}

}
