package controller;

import view.CheckerBoard;
import view.DamaBox;
import view.Pair;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import javax.swing.border.LineBorder;

import model.CheckerBoardShadow;
import model.CheckerBoardShadow.piecesType;



public class Controller {
	public static int DIMENSION=8;
	
	private CheckerBoard checkerBoard;
	private CheckerBoardShadow checkerBoardShadow;
	public void startGame() {
		this.checkerBoard = new CheckerBoard(8,8, this);//this è il controller
		this.checkerBoardShadow = new CheckerBoardShadow();
		updateCheckerBoard();

	}
	
	public void click(Pair<Integer,Integer> ev){
		
		//aggiorniamo il modello con la logica di business
		//...
		int x=ev.getX();
		int y=ev.getY();
		
		piecesType t = this.checkerBoardShadow.getType(ev.getX(), ev.getY());
		
		if (t!=piecesType.E)
		{
			//seleziono un pezzo
			this.availableRedChoices(t, ev);
			this.checkerBoardShadow.selectItem(x, y, null);
			
			
		}else {
			
			if (this.checkerBoardShadow.isSelected())//logica secondo click
			{
				//muovo il pezzo
				//todo controllo validità mossa
				this.checkerBoardShadow.movePiece(x, y);
				this.checkerBoardShadow.unselectItem();//unselect
				this.checkerBoard.resetRedBorder(); //tolgo le due scelte rosse vecchie
				
			}else {
				System.err.println("seleziona un pezzo");
			}
			
			
			
			
		}
		
		updateCheckerBoard();//aggiorniamo la vista
		
		
	}
	
	

	//turniiii
	public List<Pair<Integer,Integer>> availableRedChoices(piecesType t, Pair<Integer,Integer> ev) {
		this.checkerBoard.resetRedBorder(); 
		int x=ev.getX();
		int y=ev.getY();
		if(t==piecesType.PN) {
		
					
			//setto gli if per i casi ai lati
			System.out.println("y:"+ ev.getY());
			if(ev.getY()!=0 ) {
				if (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.E) {
					this.checkerBoard.setBorder(ev.getX()+1, ev.getY()-1);
				}
			}
			if(ev.getY()!=7 ) {

				if(this.checkerBoardShadow.getType(x+1, y+1)==piecesType.E) {
					this.checkerBoard.setBorder(ev.getX()+1, ev.getY()+1);
				}
			}

		}else if(t==piecesType.PB) {
			if(ev.getY()!=0 ) {
				if (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.E) 
				{
					this.checkerBoard.setBorder(ev.getX()-1, ev.getY()-1);
				}
			}
			if(ev.getY()!=7) {
				if (this.checkerBoardShadow.getType(x-1, y+1)==piecesType.E) 
				{
				this.checkerBoard.setBorder(ev.getX()-1, ev.getY()+1);
				}
			}

		}
		return null;

	}

	private void updateCheckerBoard() {
		for (int r=0; r<DIMENSION; r++){
			for (int c=0; c<DIMENSION; c++){
                 
				this.checkerBoard.SetPieces(r, c, this.checkerBoardShadow.getType(r, c));
				
			}
		}
	}
}
