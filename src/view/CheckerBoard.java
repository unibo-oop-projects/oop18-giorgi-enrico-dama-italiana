package view;


import javax.imageio.ImageIO;
import javax.swing.*;



import java.util.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.*;

public class CheckerBoard extends JFrame {
	private static final long serialVersionUID = -6218820567019985015L;
	private final Map<JButton,Pair<Integer,Integer>> buttons = new HashMap<>();
	private final Map<Pair<Integer,Integer>,JButton> pos = new HashMap<>();
	private Image img;
	// private final Model model;
	private final Piece piece;
	private BufferedImage icon;

	//Draw checkerboard background Black&White
	public CheckerBoard(int rows, int cols) {

		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setSize(500, 500);
		int valore=0;
		this.piece= new Piece(valore);
		JPanel panel = new JPanel(new GridLayout(rows,cols));
		this.getContentPane().add(BorderLayout.CENTER,panel);

		ActionListener al = (e)->{
			final JButton bt = (JButton)e.getSource();
			final Pair<Integer,Integer> p = buttons.get(bt);


		};

		for (int r=0; r<rows; r++){
			for (int c=0; c<cols; c++){
				final DamaBox jb = new DamaBox();

				jb.setBackground(Color.white);
				

				if((r%2==0 && c%2==0)||(r%2==1 && c%2==1)) {

					//controllo se c'è l'immagine
					/*	File imageCheck = new File("src/img/pedinaBianca.jpg");

					if(imageCheck.exists()) 
					    System.out.println("Image file found!");
					else 
					    System.out.println("Image file not found!");*/
					jb.setBackground(Color.gray);
					if (r<3) {
						ImageIcon icon = new ImageIcon("src/img/pedinaNera.png");
						Image img = icon.getImage();
						Image newimg = img.getScaledInstance(100, 100,  java.awt.Image.SCALE_SMOOTH);
						jb.setIcon(new ImageIcon(newimg));
					}
					if(r>4 && r<8) {
						ImageIcon icon = new ImageIcon("src/img/pedinaBianca.png");
						Image img = icon.getImage();
						Image newimg = img.getScaledInstance(100, 100,  java.awt.Image.SCALE_SMOOTH);
						jb.setIcon(new ImageIcon(newimg));
					}
					
				}
				jb.addActionListener(al);
				this.buttons.put(jb,new Pair<>(r,c));
				this.pos.put(new Pair<>(r,c),jb);
				panel.add(jb);

			}
		}
		this.setVisible(true);
	}

	public static void main(String[] args){
		new CheckerBoard(8,8);
	}



	

}