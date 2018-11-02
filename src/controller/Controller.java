package controller;

import view.CheckerBoard;
import view.Pair;
import java.util.ArrayList;
import java.util.List;
import model.CheckerBoardShadow;
import model.CheckerBoardShadow.piecesType;
import model.CheckerBoardShadow.playerName;



public class Controller {
	public static int DIMENSION=8;
	//private 	List<Pair<Integer,Integer>> p;
	private int turn;
	private CheckerBoard checkerBoard;
	private CheckerBoardShadow checkerBoardShadow;
	//private playerName player;

	public void startGame() {
		this.checkerBoard = new CheckerBoard(8,8, this);//this è il controller
		this.checkerBoardShadow = new CheckerBoardShadow(this);
		updateCheckerBoard();

	}
	/**
	 * 
	 * @param ev event, the current piece clicked on the view with Coordinates
	 */
	public void click(Pair<Integer,Integer> ev){

		//aggiorniamo il modello con la logica di business
		//...
		int x=ev.getX();
		int y=ev.getY();
        
		piecesType t = this.checkerBoardShadow.getType(ev.getX(), ev.getY());
		this.turn= this.checkerBoardShadow.getPlayerTurn(t);

		if(turn!=-1) {


			if (t!=piecesType.E)
			{
				this.checkerBoardShadow.selectItem(x, y, this.checkerBoardShadow.RedPathCoordinates(this.availableRedChoices(t, ev)));
				// this.firstTurn++;
			}else 
			{

				if (this.checkerBoardShadow.isSelected())//logica secondo click
				{
					this.checkerBoardShadow.movePiece(x, y );
					//this.checkerBoardShadow.eatPiece(x,y);
					this.checkerBoardShadow.unselectItem();//unselect
					this.checkerBoard.resetRedBorder(); //tolgo le due scelte rosse vecchie

				}else 
				{
					System.err.println("select a piece");
				}

			}
		}else {
			System.err.println("white piece first");
		}


		updateCheckerBoard();//aggiorniamo la vista
	}
	
	 public boolean canIEatAgain( int x, int y, playerName color) 	
	 {
		 
		Boolean eatAgain=false;
		
					 
					if (color==playerName.playerBlack && this.checkerBoardShadow.getType(x, y)==piecesType.BD) 
				     
					{
						if((y!=0 && y!=1 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WP 
								|| this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WD) && (this.checkerBoardShadow.getType(x+2, y-2)==piecesType.E))
						{
							//roster.add(new Pair<Integer, Integer>(x, y));
							eatAgain=true;
						}
						if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WP 
								|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
						{
							//roster.add(new Pair<Integer, Integer>(x, y));
							eatAgain=true;

						}
						if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y+1)==piecesType.WP
								|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.WD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
	                    {
                            
							//roster.add(new Pair<Integer, Integer>(x, y));
							eatAgain=true;

	                    }
						if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.WP
								|| this.checkerBoardShadow.getType(x-1, y-1)==piecesType.WD) && (this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E))
						{
							//roster.add(new Pair<Integer, Integer>(x, y));
							eatAgain=true;
	                    }
					} else if(color==playerName.playerWhite && this.checkerBoardShadow.getType(x, y)==piecesType.WD) 
					{
						
						if((y!=0 && y!=1 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.BP 
								|| this.checkerBoardShadow.getType(x+1, y-1)==piecesType.BD) && (this.checkerBoardShadow.getType(x+2, y-2)==piecesType.E))
						{
							//roster.add(new Pair<Integer, Integer>(x, y));
							eatAgain=true;
						}
						if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.BP 
								|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.BD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
						{
							//roster.add(new Pair<Integer, Integer>(x, y));
							eatAgain=true;
						}
						if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BP
								|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
	                    {

							//roster.add(new Pair<Integer, Integer>(x, y));
							eatAgain=true;
	                    }
						if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BP
								|| this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E))
						{
							//roster.add(new Pair<Integer, Integer>(x, y));
							eatAgain=true;
	                    }
						
					}
							
				 //2nd part normal pieces that aren't Dama
				else {
					   if ((this.checkerBoardShadow.getType(x, y)==piecesType.BP) && color==playerName.playerBlack)
						{
							if((y!=0 && y!=1 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WP 
									|| this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WD) && (this.checkerBoardShadow.getType(x+2, y-2)==piecesType.E))
							{
								//roster.add(new Pair<Integer, Integer>(x, y));
								eatAgain=true;

							}
						}
						if ((this.checkerBoardShadow.getType(x, y)==piecesType.BP) && color==playerName.playerBlack)
						{
							if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WP 
									|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
							{
								//roster.add(new Pair<Integer, Integer>(x, y));
								eatAgain=true;

							}
						}
						if((this.checkerBoardShadow.getType(x, y)==piecesType.WP) && color==playerName.playerWhite)
						{
							if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BP
									|| this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E))
							{

								//roster.add(new Pair<Integer, Integer>(x, y));
								eatAgain=true;

							}
						}
				
						if((this.checkerBoardShadow.getType(x, y)==piecesType.WP) && color==playerName.playerWhite)
						{
							if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BP
									|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
		                    {

								//roster.add(new Pair<Integer, Integer>(x, y));
								eatAgain=true;

		                    }
						}
						
					
				}
				
				
			
		 
		return eatAgain;
		 
	 }

	private List<Pair<Integer,Integer>> getPiecesPriorityToEat(playerName color)
	{
		List<Pair<Integer,Integer>> roster = new ArrayList<Pair<Integer,Integer>>();
		for (int x=0; x<CheckerBoardShadow.DIMENSION; x++)
		{
			for (int y=0;y<CheckerBoardShadow.DIMENSION; y++)
			
				 
				if (color==playerName.playerBlack && this.checkerBoardShadow.getType(x, y)==piecesType.BD) 
			     
				{
					if((y!=0 && y!=1 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WP 
							|| this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WD) && (this.checkerBoardShadow.getType(x+2, y-2)==piecesType.E))
					{
						roster.add(new Pair<Integer, Integer>(x, y));

					}
					if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WP 
							|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
					{
						roster.add(new Pair<Integer, Integer>(x, y));

					}
					if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y+1)==piecesType.WP
							|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.WD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
                    {

						roster.add(new Pair<Integer, Integer>(x, y));

                    }
					if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.WP
							|| this.checkerBoardShadow.getType(x-1, y-1)==piecesType.WD) && (this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E))
					{
						roster.add(new Pair<Integer, Integer>(x, y));
                    }
				} else if(color==playerName.playerWhite && this.checkerBoardShadow.getType(x, y)==piecesType.WD) 
				{
					
					if((y!=0 && y!=1 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.BP 
							|| this.checkerBoardShadow.getType(x+1, y-1)==piecesType.BD) && (this.checkerBoardShadow.getType(x+2, y-2)==piecesType.E))
					{
						roster.add(new Pair<Integer, Integer>(x, y));

					}
					if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.BP 
							|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.BD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
					{
						roster.add(new Pair<Integer, Integer>(x, y));

					}
					if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BP
							|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
                    {

						roster.add(new Pair<Integer, Integer>(x, y));

                    }
					if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BP
							|| this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E))
					{
						roster.add(new Pair<Integer, Integer>(x, y));
                    }
					
				}
						
			 //2nd part normal pieces that aren't Dama
			else {
				   if ((this.checkerBoardShadow.getType(x, y)==piecesType.BP) && color==playerName.playerBlack)
					{
						if((y!=0 && y!=1 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WP 
								|| this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WD) && (this.checkerBoardShadow.getType(x+2, y-2)==piecesType.E))
						{
							roster.add(new Pair<Integer, Integer>(x, y));

						}
					}
					if ((this.checkerBoardShadow.getType(x, y)==piecesType.BP) && color==playerName.playerBlack)
					{
						if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WP 
								|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
						{
							roster.add(new Pair<Integer, Integer>(x, y));

						}
					}
					if((this.checkerBoardShadow.getType(x, y)==piecesType.WP) && color==playerName.playerWhite)
					{
						if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BP
								|| this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E))
						{

							roster.add(new Pair<Integer, Integer>(x, y));

						}
					}
			
					if((this.checkerBoardShadow.getType(x, y)==piecesType.WP) && color==playerName.playerWhite)
					{
						if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BP
								|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
	                    {

							roster.add(new Pair<Integer, Integer>(x, y));

	                    }
					}
					
				
			}
			
			
		}
		return roster;

	}
     
	/*		      if (((this.checkerBoardShadow.getType(x, y)==piecesType.BD || this.checkerBoardShadow.getType(x, y)==piecesType.BP) && color==playerName.playerBlack) 
			    		  ||(this.checkerBoardShadow.getType(x, y)==piecesType.WD && color==playerName.playerWhite))
				{
					if((y!=0 && y!=1 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WP 
							|| this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WD) && (this.checkerBoardShadow.getType(x+2, y-2)==piecesType.E))
					{
						roster.add(new Pair<Integer, Integer>(x, y));

					}
				}
				if (((this.checkerBoardShadow.getType(x, y)==piecesType.BD || this.checkerBoardShadow.getType(x, y)==piecesType.BP) && color==playerName.playerBlack) 
						||(this.checkerBoardShadow.getType(x, y)==piecesType.WD && color==playerName.playerWhite))
				{
					if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WP 
							|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
					{
						roster.add(new Pair<Integer, Integer>(x, y));

					}
				}
				if (((this.checkerBoardShadow.getType(x, y)==piecesType.WD || this.checkerBoardShadow.getType(x, y)==piecesType.WP) && color==playerName.playerWhite)
						||(this.checkerBoardShadow.getType(x, y)==piecesType.BD && color==playerName.playerBlack))
				{
					if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BP
							|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
                    {

						roster.add(new Pair<Integer, Integer>(x, y));

                    }
				}
				if (((this.checkerBoardShadow.getType(x, y)==piecesType.WD || this.checkerBoardShadow.getType(x, y)==piecesType.WP) && color==playerName.playerWhite)
						||(this.checkerBoardShadow.getType(x, y)==piecesType.BD && color==playerName.playerBlack))
				{
					if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BP
							|| this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E))
					{

						roster.add(new Pair<Integer, Integer>(x, y));

					}
				}
 */
	//turniiii
	/**
	 * 
	 * @param t enum, specifies the pieces if BlackDama, WhitePiece, Empty etc..
	 * @param ev Coordinates of pieces t
	 * @return the Red coordinates of the path chosen to move the piece 
	 */
	public List<Pair<Integer,Integer>> availableRedChoices(piecesType t, Pair<Integer,Integer> ev)  {

		int flagBlack=-1;
		int flagWhite=-1;

		this.checkerBoard.resetRedBorder(); 
		int x=ev.getX();
		int y=ev.getY();
		List<Pair<Integer,Integer>> p= new ArrayList<>();


		/*playerName color;

		if (t==piecesType.WD || t==piecesType.WP)
		{
			color=player.playerWhite;

		}else if (t==piecesType.BD || t==piecesType.BP)
		{

			color=player.playerBlack;

		}*/
  //se ho qualcosa da mangiare e le coordinate del pezzo che vorrei nuovere non sono quelle del pezzo che deve mangiare, allora do errore e non continuo
		if (this.checkerBoardShadow.getMustEatPice()!=null && this.checkerBoardShadow.getMustEatPice()!=ev)
		{
			System.err.println("devi mangiare");
			return p;
		}
		if (!getPiecesPriorityToEat(this.checkerBoardShadow.getPlayerColor()).isEmpty() && 
				!getPiecesPriorityToEat(this.checkerBoardShadow.getPlayerColor()).contains(new Pair<Integer, Integer>(x, y)))
		{
			System.err.println("devi mangiare");
			return p;
		}
        /*if(this.canIEatAgain(x, y, color)) {
        	
        }*/
		if(t==piecesType.WD || t==piecesType.BD) {
			p.addAll(DamaRoute(t,ev));
		} else {


			if(this.checkerBoardShadow.getPlayerColor()==playerName.playerBlack) 
			{	
				if(t==piecesType.BP) {
					if(ev.getX()==6 || ev.getX()==5) 
					{
						p.addAll(this.createDama( t, ev));

					} else {
						if((ev.getY()!=0 && ev.getY()!=1 && ev.getX()!=6 && ev.getX()!=7 ) && (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WP 
								|| this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WD) && (this.checkerBoardShadow.getType(x+2, y-2)==piecesType.E))
						{
							this.checkerBoard.setBorder(ev.getX()+2, ev.getY()-2);
							this.checkerBoardShadow.eatPiece(x+1,y-1);
							flagBlack++;
							p.add(new Pair<>(x+2,y-2));
							//System.out.println("prova 1");

						} if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=6 && ev.getX()!=7 ) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WP 
								|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
						{
							this.checkerBoard.setBorder(ev.getX()+2, ev.getY()+2);
							this.checkerBoardShadow.eatPiece(x+1,y+1);
							p.add(new Pair<>(x+2,y+2));
							flagBlack++;
							//System.out.println("prova 2");

						}
						if(flagBlack==-1) {
							if(ev.getY()!=0 && ev.getX()!=7 && ev.getX()!=6 ) 
							{ //left
								if (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.E) 
								{

									this.checkerBoard.setBorder(ev.getX()+1, ev.getY()-1);
									this.checkerBoardShadow.eatPiece(-1,-1);
									p.add(new Pair<>(x+1,y-1)); //dava un errore strano se non sovrascrivo
								}
							}//destra
							if(ev.getY()!=7  && ev.getX()!=7 &&  ev.getX()!=6 ) 
							{ //right
								if(this.checkerBoardShadow.getType(x+1, y+1)==piecesType.E ) 
								{ //

									this.checkerBoard.setBorder(ev.getX()+1, ev.getY()+1);
									this.checkerBoardShadow.eatPiece(-1,-1);
									p.add(new Pair<>(x+1,y+1));
								}
							}
						}
					}
				}//////////////////////////////////////////////////////////////////pezzo BIANCOOOOOOOOOOOOOOO
			} 	
			else if(t==piecesType.WP) 
			{

				if(this.checkerBoardShadow.getPlayerColor()==playerName.playerWhite) 
				{	
					if(ev.getX()==1 || ev.getX()==2) 
					{
						p.addAll(this.createDama( t, ev));
					} 
					else {

						if((ev.getY()!=0 && ev.getY()!=1 && ev.getX()!=0  && ev.getX()!=1 && ev.getX()!=2) &&
								(this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BP 
								|| this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E))
						{

							this.checkerBoard.setBorder(ev.getX()-2, ev.getY()-2);
							this.checkerBoardShadow.eatPiece(x-1,y-1);
							p.add(new Pair<>(x-2,y-2));
							flagWhite++;


						}
						if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=0  && ev.getX()!=1 && ev.getX()!=2) && 
								(this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BP
								|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
						{

							this.checkerBoard.setBorder(ev.getX()-2, ev.getY()+2);
							this.checkerBoardShadow.eatPiece(x-1,y+1);
							p.add(new Pair<>(x-2,y+2));
							flagWhite++;

						} 
						if (flagWhite==-1)
						{	 
							if(ev.getY()!=0 && ev.getX()!=0 && ev.getX()!=1 )
							{ //left
								if (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.E) 
								{

									this.checkerBoard.setBorder(ev.getX()-1, ev.getY()-1);
									this.checkerBoardShadow.eatPiece(-1,-1);
									p.add(new Pair<>(x-1,y-1)); //dava un errore strano se non sovrascrivo

								}
							}
							if(ev.getY()!=7 && ev.getX()!=0 &&ev.getX()!=1 ) 
							{  //right
								if(this.checkerBoardShadow.getType(x-1, y+1)==piecesType.E)
								{

									this.checkerBoard.setBorder(ev.getX()-1, ev.getY()+1);
									this.checkerBoardShadow.eatPiece(-1,-1);
									p.add(new Pair<>(x-1,y+1));

								}
							}
						}
					}
				}
			}
		}
		for(int i=0;i<p.size();i++) {
			System.out.println("Controller: "+p.get(i).toString());
		}
		
			
		
		
		
		return p;

	}
	//////////////////////////////////////////////////////////////////////////////////////////////
	//available Dama route Quello che la dama può mangiare e se si può spostare
	private List<Pair<Integer,Integer>> DamaRoute(piecesType t, Pair<Integer, Integer> ev) {
		int flagEatBlack=-1;
		//playerName color;
		this.checkerBoard.resetRedBorder(); 
		int x=ev.getX();
		int y=ev.getY();
		List<Pair<Integer,Integer>> p= new ArrayList<>();
	/*	if (t==piecesType.WD)
		{
			color=playerName.playerWhite;

		}else if (t==piecesType.BD )
		{

			color=playerName.playerBlack;

		}*/
		if (!getPiecesPriorityToEat(this.checkerBoardShadow.getPlayerColor()).isEmpty() && 
				!getPiecesPriorityToEat(this.checkerBoardShadow.getPlayerColor()).contains(new Pair<Integer, Integer>(x, y)))
		{
			System.err.println("devi mangiare");
			return p;
		}
		if(this.checkerBoardShadow.getPlayerColor()==playerName.playerBlack) 
			{	
				if(t==piecesType.BD) {	
					if((ev.getY()!=0 && ev.getY()!=1 && ev.getX()!=6 && ev.getX()!=7) && (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WP 
							|| this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WD) && (this.checkerBoardShadow.getType(x+2, y-2)==piecesType.E))
					{
						this.checkerBoard.setBorder(ev.getX()+2, ev.getY()-2);
						this.checkerBoardShadow.eatPiece(x+1,y-1);
						p.add(new Pair<>(x+2,y-2));
						this.checkerBoardShadow.setDama(x+2, y-2);
						flagEatBlack++;

					} 
					if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=6 && ev.getX()!=7) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WP 
							|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
					{
						this.checkerBoard.setBorder(ev.getX()+2, ev.getY()+2);
						this.checkerBoardShadow.eatPiece(x+1,y+1);
						p.add(new Pair<>(x+2,y+2));
						flagEatBlack++;
						this.checkerBoardShadow.setDama(x+2, y+2);

					} 
					if((ev.getY()!=0 && ev.getY()!=1 && ev.getX()!=0  && ev.getX()!=1)
							&& (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.WP || this.checkerBoardShadow.getType(x-1, y-1)==piecesType.WD) 
							&& (this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E))
					{
						this.checkerBoard.setBorder(ev.getX()-2, ev.getY()-2);
						this.checkerBoardShadow.eatPiece(x-1,y-1);
						p.add(new Pair<>(x-2,y-2));
						this.checkerBoardShadow.setDama(x-2, y-2);
						flagEatBlack++;
						


					}
					if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=0  && ev.getX()!=1) && (this.checkerBoardShadow.getType(x-1, y+1)==piecesType.WP
							|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.WD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
					{
						this.checkerBoard.setBorder(ev.getX()-2, ev.getY()+2);
						this.checkerBoardShadow.eatPiece(x-1,y+1);
						p.add(new Pair<>(x-2,y+2));
						this.checkerBoardShadow.setDama(x-2, y+2);
						flagEatBlack++;
						

					} 
					//controllo i diagonali vicini    
					if(flagEatBlack==-1) 
					{
						if(ev.getY()!=7  && ev.getX()!=7) 
						{ //bottomRight1
							if(this.checkerBoardShadow.getType(x+1, y+1)==piecesType.E ) 
							{ //
								this.checkerBoard.setBorder(ev.getX()+1, ev.getY()+1);
								p.add(new Pair<>(x+1,y+1));
								this.checkerBoardShadow.setDama(+1, y+1);
							}
						}

						if(ev.getY()!=0 && ev.getX()!=7) //pezzo nerooo
						{ //left
							if (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.E) 
							{

								this.checkerBoard.setBorder(ev.getX()+1, ev.getY()-1);
								p.add(new Pair<>(x+1,y-1));
								this.checkerBoardShadow.setDama(x+1, y-1);
							}
						}
						if(ev.getY()!=0 && ev.getX()!=0 )
						{ //topLeft
							if (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.E) 
							{
								this.checkerBoard.setBorder(ev.getX()-1, ev.getY()-1);
								p.add(new Pair<>(x-1,y-1));
								this.checkerBoardShadow.setDama(x-1, y-1);

							}
						}
						if(ev.getY()!=7 && ev.getX()!=0) 
						{  //topRight1
							if(this.checkerBoardShadow.getType(x-1, y+1)==piecesType.E)
							{
								this.checkerBoard.setBorder(ev.getX()-1, ev.getY()+1);
								p.add(new Pair<>(x-1,y+1));
								this.checkerBoardShadow.setDama(x-2, y+2);

							}
						}
					}
					///////////////////////////////////////////////////////////WhitePiece RoutineDAma
				}
			}
		     if(this.checkerBoardShadow.getPlayerColor()==playerName.playerWhite) 
			{	
				if (t==piecesType.WD) 
				{
					if((ev.getY()!=0 && ev.getY()!=1 && ev.getX()!=6 && ev.getX()!=7) && (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.BP 
							|| this.checkerBoardShadow.getType(x+1, y-1)==piecesType.BD) && (this.checkerBoardShadow.getType(x+2, y-2)==piecesType.E))
					{
						this.checkerBoard.setBorder(ev.getX()+2, ev.getY()-2);
						this.checkerBoardShadow.eatPiece(x+1,y-1);
						p.add(new Pair<>(x+2,y-2));
						this.checkerBoardShadow.setDama(x+2, y-2);
						flagEatBlack++;

					} 
					if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=6 && ev.getX()!=7) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.BP 
							|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.BD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
					{
						this.checkerBoard.setBorder(ev.getX()+2, ev.getY()+2);
						this.checkerBoardShadow.eatPiece(x+1,y+1);
						p.add(new Pair<>(x+2,y+2));
						this.checkerBoardShadow.setDama(x+2, y+2);
						flagEatBlack++;
						//System.out.println("flagRightBlack"+flagRightBlack);

					} 
					if((ev.getY()!=0 && ev.getY()!=1 && ev.getX()!=0  && ev.getX()!=1)
							&& (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BP || this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BD) 
							&& (this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E))
					{
						this.checkerBoard.setBorder(ev.getX()-2, ev.getY()-2);
						this.checkerBoardShadow.eatPiece(x-1,y-1);
						p.add(new Pair<>(x-2,y-2));
						this.checkerBoardShadow.setDama(x-2, y-2);
						flagEatBlack++;
						//System.out.println("flagLeftWhite"+flagLeftWhite);


					}
					if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=0  && ev.getX()!=1) && (this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BP
							|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
					{
						this.checkerBoard.setBorder(ev.getX()-2, ev.getY()+2);
						this.checkerBoardShadow.eatPiece(x-1,y+1);
						p.add(new Pair<>(x-2,y+2));
						this.checkerBoardShadow.setDama(x-2, y+2);
						flagEatBlack++;
						//System.out.println("flagRightWhite"+flagRightWhite);

					} 
					//controllo i diagonali vicini    
					if(flagEatBlack==-1) 
					{
						if(ev.getY()!=7  && ev.getX()!=7) 
						{ //bottomRight1
							if(this.checkerBoardShadow.getType(x+1, y+1)==piecesType.E ) 
							{ //
								this.checkerBoard.setBorder(ev.getX()+1, ev.getY()+1);
								p.add(new Pair<>(x+1,y+1));
								this.checkerBoardShadow.setDama(x+1, y+1);
							}
						}

						if(ev.getY()!=0 && ev.getX()!=7) //pezzo nerooo
						{ //left
							if (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.E) 
							{

								this.checkerBoard.setBorder(ev.getX()+1, ev.getY()-1);
								p.add(new Pair<>(x+1,y-1)); 
								this.checkerBoardShadow.setDama(x+1, y-1);
							}
						}
						if(ev.getY()!=0 && ev.getX()!=0 )
						{ //topLeft
							if (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.E) 
							{
								this.checkerBoard.setBorder(ev.getX()-1, ev.getY()-1);
								p.add(new Pair<>(x-1,y-1));
								this.checkerBoardShadow.setDama(x-1, y-1);

							}
						}
						if(ev.getY()!=7 && ev.getX()!=0) 
						{  //topRight1
							if(this.checkerBoardShadow.getType(x-1, y+1)==piecesType.E)
							{
								this.checkerBoard.setBorder(ev.getX()-1, ev.getY()+1);
								p.add(new Pair<>(x-1,y+1));
								this.checkerBoardShadow.setDama(x-1, y+1);

							}
						}
					}

				}
			}
		
		return p;
	}
	//////////////////////////////////////////////////////////CREATE DAMA////////////////////////////////////////////////////////////////	
	//crea la Dama quando ancora ho il pezzo normale  e devo creare la dama
	private List<Pair<Integer,Integer>> createDama(piecesType t, Pair<Integer, Integer> ev) {
		// TODO Auto-generated method stub
		this.checkerBoard.resetRedBorder(); 
		int x=ev.getX();
		int y=ev.getY();
		List<Pair<Integer,Integer>> p= new ArrayList<>();
        int flag=-1;
		
		if(t==piecesType.BP) 
		{
			if ((ev.getY()!=0 && ev.getY()!=1  && ev.getX()==5)&&(this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WP ||
					(this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WD)) && this.checkerBoardShadow.getType(x+2, y-2)==piecesType.E)
			{
				this.checkerBoard.setBorder(ev.getX()+2, ev.getY()-2);
				this.checkerBoardShadow.eatPiece(x+1,y-1);
				p.add(new Pair<>(x+2,y-2)); 
				flag++;
				this.checkerBoardShadow.setDama(x+2, y-2);

			}
			if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()==5)&&((this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WP)||
					(this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WD)) && this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E)
			{				
				this.checkerBoard.setBorder(ev.getX()+2, ev.getY()+2);
				this.checkerBoardShadow.eatPiece(x+1,y+1);
				p.add(new Pair<>(x+2,y+2)); 
				flag++;
				this.checkerBoardShadow.setDama(x+2, y+2);
			}
			if(flag==-1)
			{
				if ((ev.getY()!=0 && ev.getX()==6 )&&(this.checkerBoardShadow.getType(x+1, y-1)==piecesType.E))
				{
					this.checkerBoard.setBorder(ev.getX()+1, ev.getY()-1);
					this.checkerBoardShadow.eatPiece(-1,-1);
					p.add(new Pair<>(x+1,y-1)); 
					this.checkerBoardShadow.setDama(x+1, y-1);

				}
				if((ev.getY()!=7 && ev.getX()==6)&&(this.checkerBoardShadow.getType(x+1, y+1)==piecesType.E))
				{				
					this.checkerBoard.setBorder(ev.getX()+1, ev.getY()+1);
					this.checkerBoardShadow.eatPiece(-1,-1);
					p.add(new Pair<>(x+1,y+1)); 
					this.checkerBoardShadow.setDama(x+1, y+1);
				}
			   //casi in cui x=5 ad esempio e non setto la dama //IMPLEMeNTARE WHITE
				if((ev.getY()!=7 && ev.getX()==5)&&(this.checkerBoardShadow.getType(x+1, y+1)==piecesType.E))
				{				
					this.checkerBoard.setBorder(ev.getX()+1, ev.getY()+1);
					this.checkerBoardShadow.eatPiece(-1,-1);
					p.add(new Pair<>(x+1,y+1)); 
					this.checkerBoardShadow.setDama(-1, -1);
				}
				if ((ev.getY()!=0 && ev.getX()==5 )&&(this.checkerBoardShadow.getType(x+1, y-1)==piecesType.E))
				{
					this.checkerBoard.setBorder(ev.getX()+1, ev.getY()-1);
					this.checkerBoardShadow.eatPiece(-1,-1);
					p.add(new Pair<>(x+1,y-1)); 
					this.checkerBoardShadow.setDama(-1, -1);

				}
				
			}
		}else
		if(t==piecesType.WP) 
		{
			if ((ev.getY()!=0 && ev.getY()!=1  && ev.getX()==2 )&&(this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BP
					||this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BD) && this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E)
			{
				this.checkerBoard.setBorder(ev.getX()-2, ev.getY()-2);
				this.checkerBoardShadow.eatPiece(x-1,y-1);
				p.add(new Pair<>(x-2,y-2)); 
				flag++;
				this.checkerBoardShadow.setDama(x-2, y-2);

			}
			if ((ev.getY()!=7 && ev.getY()!=6 && ev.getX()==2)&&(this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BP
					||this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BD) && this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E)
			{
				this.checkerBoard.setBorder(ev.getX()-2, ev.getY()+2);
				this.checkerBoardShadow.eatPiece(x-1,y+1);
				p.add(new Pair<>(x-2,y+2)); 
				flag++;
				this.checkerBoardShadow.setDama(x-2, y+2);

			}
			if(flag==-1) 
			{
				if ((ev.getY()!=0 && ev.getX()==1)&&(this.checkerBoardShadow.getType(x-1, y-1)==piecesType.E))
				{
					this.checkerBoard.setBorder(ev.getX()-1, ev.getY()-1);
					this.checkerBoardShadow.eatPiece(-1,-1);
					p.add(new Pair<>(x-1,y-1)); 
					this.checkerBoardShadow.setDama(x-1, y-1);

				}
				if((ev.getY()!=7 && ev.getX()==1)&&(this.checkerBoardShadow.getType(x-1, y+1)==piecesType.E))
				{				
					this.checkerBoard.setBorder(ev.getX()-1, ev.getY()+1);
					this.checkerBoardShadow.eatPiece(-1,-1);
					p.add(new Pair<>(x-1,y+1)); 
					this.checkerBoardShadow.setDama(x-1, y+1);
				}
				//casi in cui x=2 ad esempio e non setto la dama 
				if ((ev.getY()!=0 && ev.getX()==2)&&(this.checkerBoardShadow.getType(x-1, y-1)==piecesType.E))
				{
					this.checkerBoard.setBorder(ev.getX()-1, ev.getY()-1);
					this.checkerBoardShadow.eatPiece(-1,-1);
					p.add(new Pair<>(x-1,y-1)); 
					this.checkerBoardShadow.setDama(-1, -1);

				}
				if((ev.getY()!=7 && ev.getX()==2)&&(this.checkerBoardShadow.getType(x-1, y+1)==piecesType.E))
				{				
					this.checkerBoard.setBorder(ev.getX()-1, ev.getY()+1);
					this.checkerBoardShadow.eatPiece(-1,-1);
					p.add(new Pair<>(x-1,y+1)); 
					this.checkerBoardShadow.setDama(-1, -1);
				}
			}
		}
		return p;
	}
	
	
	
	/**
	 * Update the checkerBoard with pieces taken from checkerBoardShadow
	 */
	private void updateCheckerBoard() {
		for (int r=0; r<DIMENSION; r++){
			for (int c=0; c<DIMENSION; c++){

				this.checkerBoard.SetPieces(r, c, this.checkerBoardShadow.getType(r, c));

			}
		}
	}
}
