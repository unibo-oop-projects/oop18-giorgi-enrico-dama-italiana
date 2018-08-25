package controller;

import view.CheckerBoard;
import view.DamaBox;
import view.Pair;

import java.util.ArrayList;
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
	
	public void Click(Pair<Integer,Integer> ev){
		
		//aggiornaimo il modello con la logica di business
		//...
		
		
		piecesType t = this.checkerBoardShadow.getType(ev.getX(), ev.getY());
		
		if (t!=piecesType.E)
		{
			this.checkerBoardShadow.setType(ev.getX(), ev.getY(), piecesType.E);
			this.checkerBoardShadow.setType(ev.getX()+1, ev.getY(), t);
		}else {
			System.err.println("seleziona un pezzo");
		}
		
		updateCheckerBoard();//aggiornamo la vista
		
		
	}
	
	
	private void updateCheckerBoard() {
		for (int r=0; r<DIMENSION; r++){
			for (int c=0; c<DIMENSION; c++){
                 
				this.checkerBoard.SetPieces(r, c, this.checkerBoardShadow.getType(r, c));
				
			}
		}
	}
}
