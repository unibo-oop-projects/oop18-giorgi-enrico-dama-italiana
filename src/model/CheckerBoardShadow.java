package model;
import java.util.List;

import javax.swing.JOptionPane;

import controller.Controller;

import java.util.*;
import view.Pair;

public class CheckerBoardShadow {
	
	/**
	 * 
	 * @piecesType enum WP=PedinaBianca  BP=PedinaNera WD=DamaBianca BD=DamaNera
	 * 
	 *
	 */
	public  enum playerName {
		playerWhite , playerBlack
	}
	public enum piecesType {
		WP,BP,WD,BD,E;

		
	}
	public static int DIMENSION=8;
	private List<List<piecesType>> checkerBoard= new ArrayList<>();
	private playerName actualPlayer=playerName.playerWhite;
    private int turn=-1;
    private int eatPieceX=-1;
    private int eatPieceY=-1;
    private int setDamaX=-1;
    private int setDamaY=-1;
	private Pair<Integer, Integer> selectedItem;
	private List<Pair<Integer,Integer>> availableRedPath;
	private Controller controller;
	private Pair<Integer, Integer> mustEatPiece;
	private int countEat=0;
	
	public CheckerBoardShadow(Controller cont) {

		this.controller=cont;
		this.checkerBoard= new ArrayList<>();

		for (int r=0; r<DIMENSION; r++){
			this.checkerBoard.add(new ArrayList<>());
			for (int c=0; c<DIMENSION; c++){

				this.checkerBoard.get(r).add(piecesType.E);	
                //final DamaBox jb = new DamaBox();
				

				if((r%2==0 && c%2==0)||(r%2==1 && c%2==1)) {

					if (r<3) {
						this.checkerBoard.get(r).set(c,piecesType.BP);
					}
					if(r>4 && r<8) {

						this.checkerBoard.get(r).set(c,piecesType.WP);
					}

				}


			}
		}
	
		for (int r=0; r<DIMENSION; r++){	System.out.println(this.checkerBoard.get(r));	}
	}

	
	public Pair<Integer, Integer> getMustEatPiece(){
		return this.mustEatPiece;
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
		this.availableRedPath.clear();
		this.eatPieceX=-1;
		this.eatPieceY=-1;
		//this.setDamaX=-1;
		//this.setDamaY=-1;
		
	}
	public List<Pair<Integer, Integer>> RedPathCoordinates(List<Pair<Integer,Integer>> p) {
		
	
		//this.availableRedPath.addAll(p);
		this.availableRedPath = new ArrayList<>(p);
		for(int i=0;i<this.availableRedPath.size();i++) {
			System.out.println("checkerBoardShadow: "+this.availableRedPath.get(i).toString());
			}
		return this.availableRedPath;

	}
	public playerName getPlayerColor() {
		
		return actualPlayer;

	}
	public void movePiece(int x, int y ) {
		piecesType t = this.checkerBoard.get(this.selectedItem.getX()).get(this.selectedItem.getY());
		boolean canEat=false;

		for(int i=0; i<this.availableRedPath.size();i++) {// mi serve a stabilire quale delle due vie ho scelto nel caso i scelta multipla
		
		    //System.out.println("X Dama:"+this.setDamaX);
			//System.out.println("Y Dama:"+this.setDamaY);
			//se la riga di dove voglio settare la dama è 0 o7 è dama sicuramente NON é VERO DA PROBLEMI SE IO VOGLIO SPOSTARE LA DAMA IN RIGA 0
			if((((this.setDamaX ==0 || this.setDamaX==7 ) && (this.setDamaX==this.availableRedPath.get(i).getX()) && (this.setDamaY==this.availableRedPath.get(i).getY()))
					||((this.availableRedPath.get(i).getX()==0)||(this.availableRedPath.get(i).getX()==7)))&& (this.availableRedPath.get(i).getX()==x)&&(this.availableRedPath.get(i).getY()==y))//controllo se arrivo in fondo
			{
				this.checkerBoard.get(this.selectedItem.getX()).set(this.selectedItem.getY(),piecesType.E);
				if(this.eatPieceX != -1 && this.eatPieceY != -1)//sto mangiando e setto dama
				{
					this.checkerBoard.get(this.eatPieceX).set(this.eatPieceY,piecesType.E);//azzero il pezzo inmezzo
					//quando la dama deve mangiare un pezzo on aggiorna le coordinte setDamax setDamaY
					//controllo se la dama nella nuova posizione può ancora mangiare, se si non cambio il turno, se no cambio il turno
				//	System.out.println("X:"+x );
				//	System.out.println("Y:"+y );
					System.out.println("eatX:"+eatPieceX );
					System.out.println("eatY:"+eatPieceY );
					if(t==piecesType.WP && this.actualPlayer==playerName.playerWhite) 
					{
						this.checkerBoard.get(this.setDamaX).set(this.setDamaY,piecesType.WD);
						this.actualPlayer=playerName.playerWhite;
						System.out.println("actualPlayer1: "+this.actualPlayer);
					
					}else if(t==piecesType.BP && this.actualPlayer==playerName.playerBlack) //need to avoid delete on dama on row 0 or row 7
					{
						this.checkerBoard.get(this.setDamaX).set(this.setDamaY,piecesType.BD);
						this.actualPlayer=playerName.playerBlack;
						System.out.println("actualPlayer2: "+this.actualPlayer);
					
					}else if(t==piecesType.WD && this.actualPlayer==playerName.playerWhite) 
					{

						this.checkerBoard.get(this.setDamaX).set(this.setDamaY,piecesType.WD);
						this.actualPlayer=playerName.playerWhite;
						System.out.println("actualPlayer3: "+this.actualPlayer);
					
					}else if(t==piecesType.BD && this.actualPlayer==playerName.playerBlack) 
					{
						this.checkerBoard.get(this.setDamaX).set(this.setDamaY,piecesType.BD);
						this.actualPlayer=playerName.playerBlack;
						System.out.println("actualPlayer4: "+this.actualPlayer);
					
					}
				    canEat=	this.controller.canIEatAgain(setDamaX, setDamaY, actualPlayer);//TODO faccio questa cosa anche per le dame
					this.countEat++;//ho mangiato e lo incremento
					
					if (canEat && this.countEat<3) {
						this.mustEatPiece=new Pair<Integer, Integer>(setDamaX, setDamaY);
						this.controller.click(mustEatPiece);
						//this.controller.availableRedChoices(this.getType(setDamaX, setDamaX), this.mustEatPiece);
					}else {
						if(t==piecesType.BP || t==piecesType.BD ) {
							this.actualPlayer=playerName.playerWhite;
						}else if(t==piecesType.WP || t==piecesType.WD) {
							this.actualPlayer=playerName.playerBlack;
						}
						this.mustEatPiece=null;
						this.countEat=0;
					}

					
					//canEat=	this.controller.canIEatAgain(actualPlayer,this.setDamaX,this.setDamaY);
					// TODO controllo se la pedina nella nuova posizione può ancora mangiare, se si non cambio il turno, se no cambio il turno
					
					
				} 
				else if(this.eatPieceX == -1 && this.eatPieceY == -1 && x==this.availableRedPath.get(i).getX() && y==this.availableRedPath.get(i).getY())//cosa succede se muovo solo un pezzo senza mangiare e devo settare dama??
				{
					if(t==piecesType.WP ) //non sto mangiando e setto dama
					{
						this.checkerBoard.get(x).set(y,piecesType.WD);
						this.actualPlayer=playerName.playerBlack;

					}else if(t==piecesType.BP) //need to avoid delete on dama on row 0 or row 7
					{
						this.checkerBoard.get(x).set(y,piecesType.BD);
						this.actualPlayer=playerName.playerWhite;

					}else if(t==piecesType.WD) {

						this.checkerBoard.get(x).set(y,t);
						this.actualPlayer=playerName.playerBlack;

					}else if(t==piecesType.BD) {
						this.checkerBoard.get(x).set(y,t);
						this.actualPlayer=playerName.playerWhite;

					}
					System.out.println("ho solo mosso la dama di un posto");
					this.countEat=0;
				}
				//this.setDamaX=-1;
				//this.setDamaY=-1;
			}else if((x==this.availableRedPath.get(i).getX()) && (y==this.availableRedPath.get(i).getY()) && ((x!=0)||(x!=7)))
			{

					this.checkerBoard.get(this.availableRedPath.get(i).getX()).set(this.availableRedPath.get(i).getY(),t);
					this.checkerBoard.get(this.selectedItem.getX()).set(this.selectedItem.getY(),piecesType.E);//azzera il pezzo da spostare
					System.out.println("problemaaaaa "+this.actualPlayer);
					if(this.eatPieceX != -1 && this.eatPieceY != -1)//se sta mangiando
					{
						this.checkerBoard.get(this.eatPieceX).set(this.eatPieceY,piecesType.E);
						System.out.println("actualPlayeooor: "+this.actualPlayer);
					    canEat=	this.controller.canIEatAgain(x, y, actualPlayer);//TODO faccio questa cosa anche per le dame
						this.countEat++;//ho mangiato e lo incremento
						System.out.println("canEat:"+canEat);
						System.out.println("countEat:"+countEat);
						System.out.println("mustEatPiece:"+mustEatPiece);
						if (canEat && this.countEat<3) {
							this.mustEatPiece=new Pair<Integer, Integer>(this.availableRedPath.get(i).getX(), this.availableRedPath.get(i).getY());
							//this.mustEatPiece=new Pair<Integer, Integer>(x, y);
							System.out.println("COORDINATA X:"+this.availableRedPath.get(i).getX());
							System.out.println("COORDINATAY:"+this.availableRedPath.get(i).getY());
							/*System.out.println("mustEatPiece:"+mustEatPiece);*/
							//this.controller.availableRedChoices(this.getType(this.mustEatPiece.getX(), this.mustEatPiece.getY()), this.mustEatPiece);
							//this.controller.click(mustEatPiece);
						}else {
							System.out.println("NOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO");
							if(t==piecesType.BP || t==piecesType.BD ) {
								this.actualPlayer=playerName.playerWhite;
							}else if(t==piecesType.WP || t==piecesType.WD) {
								this.actualPlayer=playerName.playerBlack;
							}
							this.mustEatPiece=null;
							this.countEat=0;
						}

				
					}else {//non sto mangiando quindi st
						this.countEat=0;//TODO ma mettere in utti i punti in cui non mangio
						if(t==piecesType.BP || t==piecesType.BD ) {
							this.actualPlayer=playerName.playerWhite;
						}else if(t==piecesType.WP || t==piecesType.WD ) {
							this.actualPlayer=playerName.playerBlack;
						}
					}

				}
		}
		Winner();
	}
	//utilizzato per mangiare il pezzo in mezzo tra il pezzo selezionato e le coordinate rosse
	public void eatPiece(int x, int y) {
		// TODO Auto-generated method stub
		this.eatPieceX=x;
		this.eatPieceY=y;
		
	}
	public void setDama(int x, int y) {
		this.setDamaX=x;
		this.setDamaY=y;
	//	System.out.println("X DamaBefore:"+this.setDamaX);
	//	System.out.println("Y DamaBefore:"+this.setDamaY);
	}	
		

	//stabilisce il turno del giocatore
	public int getPlayerTurn(piecesType t) {
		
		if(piecesType.WP==t && this.turn==-1) {
			turn++;
		}

  //System.out.println("turnooooo"+turn);
		
		return turn;
		
	}
	
	public void Winner() 
	{
		int countBlack=0;
		int countWhite=0;

		for (int r=0; r<8; r++)
		{
			for (int c=0; c<8; c++)
			{

				if(this.checkerBoard.get(r).get(c)== piecesType.BD || this.checkerBoard.get(r).get(c)== piecesType.BP) 
				{
					countBlack++;
				}
				else if(this.checkerBoard.get(r).get(c)== piecesType.WD || this.checkerBoard.get(r).get(c)== piecesType.WP)
				{
					countWhite++;
				}
			}

		}
		if(countWhite==0 )
		{
			JOptionPane.showMessageDialog(null, "Winner Black");
			System.exit(0);
		}
		if(countBlack==0 )
		{
			JOptionPane.showMessageDialog(null, "Winner White");
			System.exit(0);
		}

	}

}
