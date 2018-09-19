package model;
import javax.swing.*;
import javax.swing.border.LineBorder;

import java.awt.*;
import java.util.List;
import java.util.*;

import view.DamaBox;
import view.Pair;

public class CheckerBoardShadow {
	//pedina bianca pedina nera etc..
	public enum piecesType {
		PB,PN,DB,DN,E;

		
	}
	public static int DIMENSION=8;
	private List<List<piecesType>> checkerBoard;

	public CheckerBoardShadow() {

		this.checkerBoard= new ArrayList<>();

		for (int r=0; r<DIMENSION; r++){
			this.checkerBoard.add(new ArrayList<>());
			for (int c=0; c<DIMENSION; c++){

				this.checkerBoard.get(r).add(piecesType.E);	

				final DamaBox jb = new DamaBox();
				

				if((r%2==0 && c%2==0)||(r%2==1 && c%2==1)) {

					if (r<3) {
						this.checkerBoard.get(r).set(c,piecesType.PN);
						//jb.setBorder(new LineBorder(Color.RED,4));

					}
					if(r>4 && r<8) {

						this.checkerBoard.get(r).set(c,piecesType.PB);
					}

				}


			}
		}
	
		for (int r=0; r<DIMENSION; r++){	System.out.println(this.checkerBoard.get(r));	}
	}
	
	public piecesType getType (int x, int y)
	{
		return this.checkerBoard.get(x).get(y);
	}
	
	public piecesType setType (int x, int y, piecesType pt)
	{
		return this.checkerBoard.get(x).set(y,pt);
	}
	
	public void setRedBorder(int x, int y, piecesType pt) {
		// TODO Auto-generated method stub
		JButton jb = new JButton();
		
	//	return pt.setBorder(new LineBorder(Color.RED,4));
	}

}
