package model;
import javax.swing.*;
import javax.swing.border.LineBorder;

import org.junit.runners.Parameterized.Parameter;

import java.awt.*;
import java.util.List;
import java.util.*;

import view.DamaBox;
import view.Pair;

public class CheckerBoardShadow {
	
	/**
	 * 
	 * @piecesType enum PB=PedinaBianca  PN=PedinaNera DB=DamaBianca DN=DamaNera
	 * 
	 *
	 */
	
	public enum piecesType {
		PB,PN,DB,DN,E;

		
	}
	public static int DIMENSION=8;
	private List<List<piecesType>> checkerBoard;

	private Pair<Integer, Integer> selectedItem;
	private List<Pair<Integer,Integer>> availablePath;
	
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
	
	public void selectItem(int x,int y, Pair<Pair<Integer,Integer>,Pair<Integer,Integer>> aP )
	{
		this.selectedItem=new Pair<Integer, Integer>(x, y);
		//this.availablePath=ac;
	}
	
	public boolean isSelected()
	{
		return this.selectedItem!=null;
		
	}
	
	public void unselectItem() {
		this.selectedItem=null;
		this.availablePath=null;
	}
	
	public void movePiece(int x, int y) {
		piecesType t = this.checkerBoard.get(this.selectedItem.getX()).get(this.selectedItem.getY());
		this.checkerBoard.get(this.selectedItem.getX()).set(this.selectedItem.getY(),piecesType.E);
		
		this.checkerBoard.get(x).set(y,t);
		
	}
	
	

}
