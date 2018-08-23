package application;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

import controller.Controller;




public class PlayDama extends JFrame{
;
	
	
	
	public static void main(String[] args) {

		//Lancio la schermata iniziale
		Controller c = new Controller();
		c.startGame();
		//new CheckerBoard(8,8);



	}

}
