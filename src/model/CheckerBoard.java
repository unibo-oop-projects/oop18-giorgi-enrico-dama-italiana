package model;
import javax.swing.*;
import java.util.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CheckerBoard extends JFrame {
	private static final long serialVersionUID = -6218820567019985015L;
	private final Map<JButton,Pair<Integer,Integer>> buttons = new HashMap<>();
	private final Map<Pair<Integer,Integer>,JButton> pos = new HashMap<>();
	// private final Model model;

	public CheckerBoard(int rows, int cols) {

		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setSize(500, 500);

		JPanel panel = new JPanel(new GridLayout(rows,cols));
		this.getContentPane().add(BorderLayout.CENTER,panel);

		ActionListener al = (e)->{
			final JButton bt = (JButton)e.getSource();
			final Pair<Integer,Integer> p = buttons.get(bt);


		};

		for (int r=0; r<rows; r++){
			for (int c=0; c<cols; c++){
				final JButton jb = new JButton("");
				
				jb.setBackground(Color.white);
				
				if((r%2==0 && c%2==0)||(r%2==1 && c%2==1)) {
					jb.setBackground(Color.black);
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
