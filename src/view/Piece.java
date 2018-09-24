package view;
import javax.swing.ImageIcon;
//piece sta per pedina dama
import javax.swing.*;




public class Piece extends JButton {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -3957762944098659091L;
/**
 * 
 * @param valore
 */
	public Piece(int valore) {
		
		if(valore==1)
		{
			this.setIcon(new ImageIcon("src/img/pedinaBianca.png"));
		}
		else if(valore==2){
			this.setIcon(new ImageIcon("src/img/pedinaNera.png"));	
		}
		else if(valore==3){
			this.setIcon(new ImageIcon("src/img/damaBianca.png"));	
		}
		else if(valore==4){
			this.setIcon(new ImageIcon("src/img/damaNera.png"));
		}		
		
	}

}
