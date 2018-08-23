package view;
import javax.swing.ImageIcon;
//piece sta per pedina dama
import javax.swing.*;




public class Piece extends JButton {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -3957762944098659091L;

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
		
		//this.addActionListener(this);
	}

}
/*
 * 
import javax.swing.ImageIcon;

import model.Scacchiera;



public class Pedina extends Casella {

	
	public Pedina(int valore) {
		
		if(valore==1)
		{
			this.setIcon(Scacchiera.damaPokemon ? new ImageIcon("img/pokemon_pedinaB.png") : new ImageIcon("img/pedinaB.png"));
		}
		else if(valore==2){
			this.setIcon(Scacchiera.damaPokemon ? new ImageIcon("img/pokemon_pedinaN.png") : new ImageIcon("img/pedinaN.png"));	
		}
		else if(valore==3){
			this.setIcon(Scacchiera.damaPokemon ? new ImageIcon("img/pokemon_damaB.png") : new ImageIcon("img/damaB.png"));	
		}
		else if(valore==4){
			this.setIcon(Scacchiera.damaPokemon ? new ImageIcon("img/pokemon_damaN.png") : new ImageIcon("img/damaN.png"));
		}		
		
		//this.addActionListener(this);
	}




}

 */
