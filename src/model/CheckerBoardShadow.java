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
	private List<List<piecesType>> checkerBoard= new ArrayList<>();

	private Pair<Integer, Integer> selectedItem;
	private List<Pair<Integer,Integer>> availableRedPath = new ArrayList<>();
	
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
						

					}
					if(r>4 && r<8) {

						this.checkerBoard.get(r).set(c,piecesType.PB);
					}

				}


			}
		}
	
		for (int r=0; r<DIMENSION; r++){	System.out.println(this.checkerBoard.get(r));	}
	}
	/**
	 * 
	 * @param x
	 * @param y
	 * @return
	 */
	public piecesType getType (int x, int y)
	{
		return this.checkerBoard.get(x).get(y);
	}
	
	public piecesType setType (int x, int y, piecesType pt)
	{
		return this.checkerBoard.get(x).set(y,pt);
	}
	
	public void selectItem(int x,int y, List<Pair<Integer,Integer>> availableRedpath )
	{
		this.selectedItem=new Pair<Integer, Integer>(x, y);
		this.availableRedPath=availableRedpath;
	}
	
	public boolean isSelected()
	{
		return this.selectedItem!=null;
		
	}
	
	public void unselectItem() {
		this.selectedItem=null;
		this.availableRedPath=null;
	}
	public List<Pair<Integer, Integer>> RedPathCoordinates(List<Pair<Integer,Integer>> p) {
		
		//System.out.println();
		this.availableRedPath.addAll(p);
		for(int i=0;i<this.availableRedPath.size();i++) {
			System.out.println("checkerBoardShadow: "+this.availableRedPath.get(i).toString());
			}
		return this.availableRedPath;
		
	}
	public void movePiece(int x, int y ) {
		piecesType t = this.checkerBoard.get(this.selectedItem.getX()).get(this.selectedItem.getY());
		 //azzera la posizione precedente del pezzo
		//this.availableRedPath.addAll(p);
		/*if(this.availableRedPath==null) {
			System.out.println("è null");
		}else {
			System.out.println("non è null");
		}*/
		/*for(int i=0;i<this.availableRedPath.size();i++) {
			System.out.println("checkerBoardShadow: "+this.availableRedPath.get(i).toString());
			}*/
		/*	System.out.println("lista 0 ->X: "+this.availableRedPath.get(0).getX());
     	System.out.println("lista 0 ->Y: "+this.availableRedPath.get(0).getY());
		System.out.println("lista 1 ->X: "+this.availableRedPath.get(1).getX());
		System.out.println("lista 1 ->Y: "+this.availableRedPath.get(1).getY());*/
		for(int i=0; i<this.availableRedPath.size();i++) {
			if((x==this.availableRedPath.get(i).getX() && y==this.availableRedPath.get(i).getY())){
				this.checkerBoard.get(x).set(y,t);
                this.checkerBoard.get(this.selectedItem.getX()).set(this.selectedItem.getY(),piecesType.E);
			} else {
				System.out.println("mossa non valida");
			}
		}
		
	}

	
	
	

}
