package application;
import javax.swing.*;
import controller.Controller;





public class PlayDama extends JFrame{
;
	
	
	
	/**
	 *  start the game
	 */
	private static final long serialVersionUID = -3152739538661070117L;

	public static void main(String[] args) {

		//Lancio la schermata iniziale
		Controller c = new Controller();
		c.startGame();
		



	}

}
