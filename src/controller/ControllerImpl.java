package controller;

import view.CheckerBoardImpl;
import view.Pair;
import java.util.ArrayList;
import java.util.List;
import model.CheckerBoardShadow.piecesType;
import model.CheckerBoardShadow.playerName;
import model.CheckerBoardShadowImpl;


public class ControllerImpl implements Controller
{
	public static int DIMENSION=8;
	private int turn;
	private CheckerBoardImpl checkerBoardImpl;
	private CheckerBoardShadowImpl checkerBoardShadowImpl;
	List<Pair<Integer,Integer>> piecesIcanEatList = new ArrayList<>();
	
	public void startGame()
	{
		this.checkerBoardImpl = new CheckerBoardImpl(8,8, this);//this is the controller
		this.checkerBoardShadowImpl = new CheckerBoardShadowImpl(this);
		updateCheckerBoard();

	}
	

	public void startNewGame()
	{
		if (this.checkerBoardImpl!=null)
		{
			this.checkerBoardImpl.close();
			
		}
		startGame();
	}
	
	/**
	 * 
	 * @param ev event, the current piece clicked on the view with Coordinates
	 */
	public void click(Pair<Integer,Integer> ev)  //aggiuntoooooooooooooooooooooo
	{
		int x=ev.getX();
		int y=ev.getY();

		piecesType t = this.checkerBoardShadowImpl.getType(ev.getX(), ev.getY());
		this.turn= this.checkerBoardShadowImpl.getPlayerTurn(t);

		if(turn!=-1) 
		{


			if (t!=piecesType.E)
			{
				this.checkerBoardShadowImpl.selectItem(x, y, this.checkerBoardShadowImpl.RedPathCoordinates(this.availableRedChoices(t, ev)));
				
			}else 
			{

				if (this.checkerBoardShadowImpl.isSelected())//second click logic
				{
					this.checkerBoardShadowImpl.movePiece(x, y );
					this.checkerBoardShadowImpl.unselectItem();//unselect the piece /// null pointer excepetion inoltre devo cambiare i nomi?
					this.checkerBoardImpl.resetRedBorder(); 

				}else 
				{
					System.err.println("select a piece");
				}

			}
		}else 
		{
			System.err.println("white piece first");
		}

		updateCheckerBoard();
	}



	public boolean canIEatAgain( int x, int y, playerName color) 	
	{
		Boolean eatAgain=false;

		if (color==playerName.playerBlack && this.checkerBoardShadowImpl.getType(x, y)==piecesType.BD) 

		{
			if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.WP
					|| this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.WD) && (this.checkerBoardShadowImpl.getType(x-2, y+2)==piecesType.E))
			{

				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x-2, y+2));
				eatAgain=true;

			}
			if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.WP
					|| this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.WD) && (this.checkerBoardShadowImpl.getType(x-2, y-2)==piecesType.E))
			{
				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x-2, y-2));
				eatAgain=true;
			}
			if((y!=0 && y!=1 && x!=6 && x!=7) && (this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.WP 
					|| this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.WD) && (this.checkerBoardShadowImpl.getType(x+2, y-2)==piecesType.E))
			{
				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x+2, y-2));
				eatAgain=true;
			}
			if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.WP 
					|| this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadowImpl.getType(x+2, y+2)==piecesType.E))
			{
				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x+2, y+2));
				eatAgain=true;

			}
			
		} else if(color==playerName.playerWhite && this.checkerBoardShadowImpl.getType(x, y)==piecesType.WD) 
		{

		
			if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.BP
					|| this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadowImpl.getType(x-2, y+2)==piecesType.E))
			{

				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x-2, y+2));
				eatAgain=true;
			}
			if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.BP
					|| this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.BD) && (this.checkerBoardShadowImpl.getType(x-2, y-2)==piecesType.E))
			{
				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x-2, y-2));
				eatAgain=true;
			}
			if((y!=0 && y!=1 && x!=6 && x!=7) && (this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.BP 
					|| this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.BD) && (this.checkerBoardShadowImpl.getType(x+2, y-2)==piecesType.E))
			{
				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x+2, y-2));
				eatAgain=true;
			}
			if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.BP 
					|| this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.BD)&& (this.checkerBoardShadowImpl.getType(x+2, y+2)==piecesType.E))
			{
				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x+2, y+2));
				eatAgain=true;
			}
		}

		//2nd part normal pieces that aren't Dama
		else {
			if ((this.checkerBoardShadowImpl.getType(x, y)==piecesType.BP) && color==playerName.playerBlack)
			{
				if((y!=0 && y!=1 && x!=6 && x!=7) && (this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.WP 
						|| this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.WD) && (this.checkerBoardShadowImpl.getType(x+2, y-2)==piecesType.E))
				{
					this.piecesIcanEatList .add(new Pair<Integer, Integer>(x+2, y-2));
					eatAgain=true;

				}
			}
			if ((this.checkerBoardShadowImpl.getType(x, y)==piecesType.BP) && color==playerName.playerBlack)
			{
				if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.WP 
						|| this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadowImpl.getType(x+2, y+2)==piecesType.E))
				{
					this.piecesIcanEatList .add(new Pair<Integer, Integer>(x+2, y+2));
					eatAgain=true;

				}
			}
			if((this.checkerBoardShadowImpl.getType(x, y)==piecesType.WP) && color==playerName.playerWhite)
			{
				if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.BP
						|| this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.BD) && (this.checkerBoardShadowImpl.getType(x-2, y-2)==piecesType.E))
				{

					this.piecesIcanEatList .add(new Pair<Integer, Integer>(x-2, y-2));
					eatAgain=true;

				}
			}

			if((this.checkerBoardShadowImpl.getType(x, y)==piecesType.WP) && color==playerName.playerWhite)
			{
				if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.BP
						|| this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadowImpl.getType(x-2, y+2)==piecesType.E))
				{

					this.piecesIcanEatList .add(new Pair<Integer, Integer>(x-2, y+2));
					eatAgain=true;

				}
			}


		}

		return eatAgain;

	}

	public List<Pair<Integer,Integer>> getPiecesPriorityToEat(playerName color)
	{
		List<Pair<Integer,Integer>> roster = new ArrayList<Pair<Integer,Integer>>();
		for (int x=0; x<CheckerBoardShadowImpl.DIMENSION; x++)
		{
			for (int y=0;y<CheckerBoardShadowImpl.DIMENSION; y++)


				if (color==playerName.playerBlack && this.checkerBoardShadowImpl.getType(x, y)==piecesType.BD) 

				{
					if((y!=0 && y!=1 && x!=6 && x!=7) && (this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.WP 
							|| this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.WD) && (this.checkerBoardShadowImpl.getType(x+2, y-2)==piecesType.E))
					{
						roster.add(new Pair<Integer, Integer>(x, y));

					}
					if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.WP 
							|| this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadowImpl.getType(x+2, y+2)==piecesType.E))
					{
						roster.add(new Pair<Integer, Integer>(x, y));

					}
					if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.WP
							|| this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.WD) && (this.checkerBoardShadowImpl.getType(x-2, y+2)==piecesType.E))
					{

						roster.add(new Pair<Integer, Integer>(x, y));

					}
					if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.WP
							|| this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.WD) && (this.checkerBoardShadowImpl.getType(x-2, y-2)==piecesType.E))
					{
						roster.add(new Pair<Integer, Integer>(x, y));
					}
				} else if(color==playerName.playerWhite && this.checkerBoardShadowImpl.getType(x, y)==piecesType.WD) 
				{

					if((y!=0 && y!=1 && x!=6 && x!=7) && (this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.BP 
							|| this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.BD) && (this.checkerBoardShadowImpl.getType(x+2, y-2)==piecesType.E))
					{
						roster.add(new Pair<Integer, Integer>(x, y));

					}
					if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.BP 
							|| this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.BD)&& (this.checkerBoardShadowImpl.getType(x+2, y+2)==piecesType.E))
					{
						roster.add(new Pair<Integer, Integer>(x, y));

					}
					if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.BP
							|| this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadowImpl.getType(x-2, y+2)==piecesType.E))
					{

						roster.add(new Pair<Integer, Integer>(x, y));

					}
					if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.BP
							|| this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.BD) && (this.checkerBoardShadowImpl.getType(x-2, y-2)==piecesType.E))
					{
						roster.add(new Pair<Integer, Integer>(x, y));
					}

				}

			//2nd part normal pieces that aren't Dama
				else {
					if ((this.checkerBoardShadowImpl.getType(x, y)==piecesType.BP) && color==playerName.playerBlack)
					{
						if((y!=0 && y!=1 && x!=6 && x!=7) && (this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.WP 
								|| this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.WD) && (this.checkerBoardShadowImpl.getType(x+2, y-2)==piecesType.E))
						{
							roster.add(new Pair<Integer, Integer>(x, y));

						}
					}
					if ((this.checkerBoardShadowImpl.getType(x, y)==piecesType.BP) && color==playerName.playerBlack)
					{
						if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.WP 
								|| this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadowImpl.getType(x+2, y+2)==piecesType.E))
						{
							roster.add(new Pair<Integer, Integer>(x, y));

						}
					}
					if((this.checkerBoardShadowImpl.getType(x, y)==piecesType.WP) && color==playerName.playerWhite)
					{
						if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.BP
								|| this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.BD) && (this.checkerBoardShadowImpl.getType(x-2, y-2)==piecesType.E))
						{

							roster.add(new Pair<Integer, Integer>(x, y));

						}
					}

					if((this.checkerBoardShadowImpl.getType(x, y)==piecesType.WP) && color==playerName.playerWhite)
					{
						if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.BP
								|| this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadowImpl.getType(x-2, y+2)==piecesType.E))
						{

							roster.add(new Pair<Integer, Integer>(x, y));

						}
					}

				}

		}
		return roster;

	}


	public List<Pair<Integer,Integer>> availableRedChoices(piecesType t, Pair<Integer,Integer> ev)  {

		int flagBlack=-1;
		int flagWhite=-1;
		this.checkerBoardImpl.resetRedBorder(); 
		int x=ev.getX();
		int y=ev.getY();
		List<Pair<Integer,Integer>> p= new ArrayList<>();

		if (this.checkerBoardShadowImpl.getMustEatPiece()!=null && this.checkerBoardShadowImpl.getMustEatPiece()!=ev)
		{
			
			System.err.println("devi mangiare1");
			p.addAll(piecesIcanEatList);
		}
		if (!getPiecesPriorityToEat(this.checkerBoardShadowImpl.getPlayerColor()).isEmpty() && 
				!getPiecesPriorityToEat(this.checkerBoardShadowImpl.getPlayerColor()).contains(new Pair<Integer, Integer>(x, y)))
		{
			System.err.println("devi mangiare2");
			return p;
		}
		
		if(t==piecesType.WD || t==piecesType.BD) {
			p.addAll(damaRoute(t,ev));
		} else {


			if(this.checkerBoardShadowImpl.getPlayerColor()==playerName.playerBlack) 
			{	
				if(t==piecesType.BP) {
					if(ev.getX()==6 || ev.getX()==5) 
					{
						p.addAll(this.createDama( t, ev));

					} else {
						if((ev.getY()!=0 && ev.getY()!=1 && ev.getX()!=6 && ev.getX()!=7 ) && (this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.WP 
								|| this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.WD) && (this.checkerBoardShadowImpl.getType(x+2, y-2)==piecesType.E))
						{
							this.checkerBoardImpl.setBorder(ev.getX()+2, ev.getY()-2);
							this.checkerBoardShadowImpl.getEatPiece(x+1,y-1);
							flagBlack++;
							p.add(new Pair<>(x+2,y-2));
							
						} if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=6 && ev.getX()!=7 ) && (this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.WP 
								|| this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadowImpl.getType(x+2, y+2)==piecesType.E))
						{
							this.checkerBoardImpl.setBorder(ev.getX()+2, ev.getY()+2);
							this.checkerBoardShadowImpl.getEatPiece(x+1,y+1);
							p.add(new Pair<>(x+2,y+2));
							flagBlack++;
							

						}
						if(flagBlack==-1) {
							if(ev.getY()!=0 && ev.getX()!=7 && ev.getX()!=6 ) 
							{ //Bottomleft
								if (this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.E) 
								{

									this.checkerBoardImpl.setBorder(ev.getX()+1, ev.getY()-1);
									this.checkerBoardShadowImpl.getEatPiece(-1,-1);
									p.add(new Pair<>(x+1,y-1)); 
								}
							}
							if(ev.getY()!=7  && ev.getX()!=7 &&  ev.getX()!=6 ) 
							{ //Bottomright
								if(this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.E ) 
								{ //

									this.checkerBoardImpl.setBorder(ev.getX()+1, ev.getY()+1);
									this.checkerBoardShadowImpl.getEatPiece(-1,-1);
									p.add(new Pair<>(x+1,y+1));
								}
							}
						}
					}
				}
			} 	//white pieces
			else if(t==piecesType.WP) 
			{

				if(this.checkerBoardShadowImpl.getPlayerColor()==playerName.playerWhite) 
				{	
					if(ev.getX()==1 || ev.getX()==2) 
					{
						p.addAll(this.createDama( t, ev));
					} 
					else {

						if((ev.getY()!=0 && ev.getY()!=1 && ev.getX()!=0  && ev.getX()!=1 && ev.getX()!=2) &&
								(this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.BP 
								|| this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.BD) && (this.checkerBoardShadowImpl.getType(x-2, y-2)==piecesType.E))
						{

							this.checkerBoardImpl.setBorder(ev.getX()-2, ev.getY()-2);
							this.checkerBoardShadowImpl.getEatPiece(x-1,y-1);
							p.add(new Pair<>(x-2,y-2));
							flagWhite++;


						}
						if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=0  && ev.getX()!=1 && ev.getX()!=2) && 
								(this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.BP
								|| this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadowImpl.getType(x-2, y+2)==piecesType.E))
						{

							this.checkerBoardImpl.setBorder(ev.getX()-2, ev.getY()+2);
							this.checkerBoardShadowImpl.getEatPiece(x-1,y+1);
							p.add(new Pair<>(x-2,y+2));
							flagWhite++;

						} 
						if (flagWhite==-1)
						{	 
							if(ev.getY()!=0 && ev.getX()!=0 && ev.getX()!=1 )
							{ //left
								if (this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.E) 
								{

									this.checkerBoardImpl.setBorder(ev.getX()-1, ev.getY()-1);
									this.checkerBoardShadowImpl.getEatPiece(-1,-1);
									p.add(new Pair<>(x-1,y-1)); 

								}
							}
							if(ev.getY()!=7 && ev.getX()!=0 &&ev.getX()!=1 ) 
							{  //right
								if(this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.E)
								{

									this.checkerBoardImpl.setBorder(ev.getX()-1, ev.getY()+1);
									this.checkerBoardShadowImpl.getEatPiece(-1,-1);
									p.add(new Pair<>(x-1,y+1));

								}
							}
						}
					}
				}
			}
		}
		
		return p;

	}


	public List<Pair<Integer,Integer>> damaRoute(piecesType t, Pair<Integer, Integer> ev)
	{
		int flagEatBlack=-1;
		this.checkerBoardImpl.resetRedBorder(); 
		int x=ev.getX();
		int y=ev.getY();
		List<Pair<Integer,Integer>> p= new ArrayList<>();

		if (!getPiecesPriorityToEat(this.checkerBoardShadowImpl.getPlayerColor()).isEmpty() && 
				!getPiecesPriorityToEat(this.checkerBoardShadowImpl.getPlayerColor()).contains(new Pair<Integer, Integer>(x, y)))
		{
			System.err.println("devi mangiare");
			return p;
		}
		if(this.checkerBoardShadowImpl.getPlayerColor()==playerName.playerBlack) 
		{	
			if(t==piecesType.BD) 
			{	
				if((ev.getY()!=0 && ev.getY()!=1 && ev.getX()!=6 && ev.getX()!=7) && (this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.WP 
						|| this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.WD) && (this.checkerBoardShadowImpl.getType(x+2, y-2)==piecesType.E))
				{
					this.checkerBoardImpl.setBorder(ev.getX()+2, ev.getY()-2);
					this.checkerBoardShadowImpl.getEatPiece(x+1,y-1);
					p.add(new Pair<>(x+2,y-2));
					this.checkerBoardShadowImpl.setDama(x+2, y-2);
					flagEatBlack++;

				} 
				if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=6 && ev.getX()!=7) && (this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.WP 
						|| this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadowImpl.getType(x+2, y+2)==piecesType.E))
				{
					this.checkerBoardImpl.setBorder(ev.getX()+2, ev.getY()+2);
					this.checkerBoardShadowImpl.getEatPiece(x+1,y+1);
					p.add(new Pair<>(x+2,y+2));
					flagEatBlack++;
					this.checkerBoardShadowImpl.setDama(x+2, y+2);

				} 
				if((ev.getY()!=0 && ev.getY()!=1 && ev.getX()!=0  && ev.getX()!=1)
						&& (this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.WP || this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.WD) 
						&& (this.checkerBoardShadowImpl.getType(x-2, y-2)==piecesType.E))
				{
					this.checkerBoardImpl.setBorder(ev.getX()-2, ev.getY()-2);
					this.checkerBoardShadowImpl.getEatPiece(x-1,y-1);
					p.add(new Pair<>(x-2,y-2));
					this.checkerBoardShadowImpl.setDama(x-2, y-2);
					flagEatBlack++;



				}
				if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=0  && ev.getX()!=1) && (this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.WP
						|| this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.WD) && (this.checkerBoardShadowImpl.getType(x-2, y+2)==piecesType.E))
				{
					this.checkerBoardImpl.setBorder(ev.getX()-2, ev.getY()+2);
					this.checkerBoardShadowImpl.getEatPiece(x-1,y+1);
					p.add(new Pair<>(x-2,y+2));
					this.checkerBoardShadowImpl.setDama(x-2, y+2);
					flagEatBlack++;


				} 
				if(flagEatBlack==-1) 
				{
					if(ev.getY()!=7  && ev.getX()!=7) 
					{ 
						if(this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.E ) 
						{ 
							this.checkerBoardImpl.setBorder(ev.getX()+1, ev.getY()+1);
							p.add(new Pair<>(x+1,y+1));
							this.checkerBoardShadowImpl.setDama(+1, y+1);
						}
					}

					if(ev.getY()!=0 && ev.getX()!=7) 
					{ 
						if (this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.E) 
						{

							this.checkerBoardImpl.setBorder(ev.getX()+1, ev.getY()-1);
							p.add(new Pair<>(x+1,y-1));
							this.checkerBoardShadowImpl.setDama(x+1, y-1);
						}
					}
					if(ev.getY()!=0 && ev.getX()!=0 )
					{ 
						if (this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.E) 
						{
							this.checkerBoardImpl.setBorder(ev.getX()-1, ev.getY()-1);
							p.add(new Pair<>(x-1,y-1));
							this.checkerBoardShadowImpl.setDama(x-1, y-1);

						}
					}
					if(ev.getY()!=7 && ev.getX()!=0) 
					{  
						if(this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.E)
						{
							this.checkerBoardImpl.setBorder(ev.getX()-1, ev.getY()+1);
							p.add(new Pair<>(x-1,y+1));
							this.checkerBoardShadowImpl.setDama(x-2, y+2);

						}
					}
				}
			}
		}
		if(this.checkerBoardShadowImpl.getPlayerColor()==playerName.playerWhite) 
		{	
			if (t==piecesType.WD) 
			{
				if((ev.getY()!=0 && ev.getY()!=1 && ev.getX()!=6 && ev.getX()!=7) && (this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.BP 
						|| this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.BD) && (this.checkerBoardShadowImpl.getType(x+2, y-2)==piecesType.E))
				{
					this.checkerBoardImpl.setBorder(ev.getX()+2, ev.getY()-2);
					this.checkerBoardShadowImpl.getEatPiece(x+1,y-1);
					p.add(new Pair<>(x+2,y-2));
					this.checkerBoardShadowImpl.setDama(x+2, y-2);
					flagEatBlack++;

				} 
				if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=6 && ev.getX()!=7) && (this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.BP 
						|| this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.BD)&& (this.checkerBoardShadowImpl.getType(x+2, y+2)==piecesType.E))
				{
					this.checkerBoardImpl.setBorder(ev.getX()+2, ev.getY()+2);
					this.checkerBoardShadowImpl.getEatPiece(x+1,y+1);
					p.add(new Pair<>(x+2,y+2));
					this.checkerBoardShadowImpl.setDama(x+2, y+2);
					flagEatBlack++;
				}

				if((ev.getY()!=0 && ev.getY()!=1 && ev.getX()!=0  && ev.getX()!=1)
						&& (this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.BP || this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.BD) 
						&& (this.checkerBoardShadowImpl.getType(x-2, y-2)==piecesType.E))
				{
					this.checkerBoardImpl.setBorder(ev.getX()-2, ev.getY()-2);
					this.checkerBoardShadowImpl.getEatPiece(x-1,y-1);
					p.add(new Pair<>(x-2,y-2));
					this.checkerBoardShadowImpl.setDama(x-2, y-2);
					flagEatBlack++;

				}
				if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=0  && ev.getX()!=1) && (this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.BP
						|| this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadowImpl.getType(x-2, y+2)==piecesType.E))
				{
					this.checkerBoardImpl.setBorder(ev.getX()-2, ev.getY()+2);
					this.checkerBoardShadowImpl.getEatPiece(x-1,y+1);
					p.add(new Pair<>(x-2,y+2));
					this.checkerBoardShadowImpl.setDama(x-2, y+2);
					flagEatBlack++;

				} 

				if(flagEatBlack==-1) 
				{
					if(ev.getY()!=7  && ev.getX()!=7) 
					{ 
						if(this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.E ) 
						{ 
							this.checkerBoardImpl.setBorder(ev.getX()+1, ev.getY()+1);
							p.add(new Pair<>(x+1,y+1));
							this.checkerBoardShadowImpl.setDama(x+1, y+1);
						}
					}

					if(ev.getY()!=0 && ev.getX()!=7) 
					{ 
						if (this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.E) 
						{

							this.checkerBoardImpl.setBorder(ev.getX()+1, ev.getY()-1);
							p.add(new Pair<>(x+1,y-1)); 
							this.checkerBoardShadowImpl.setDama(x+1, y-1);
						}
					}
					if(ev.getY()!=0 && ev.getX()!=0 )
					{ 
						if (this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.E) 
						{
							this.checkerBoardImpl.setBorder(ev.getX()-1, ev.getY()-1);
							p.add(new Pair<>(x-1,y-1));
							this.checkerBoardShadowImpl.setDama(x-1, y-1);

						}
					}
					if(ev.getY()!=7 && ev.getX()!=0) 
					{  
						if(this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.E)
						{
							this.checkerBoardImpl.setBorder(ev.getX()-1, ev.getY()+1);
							p.add(new Pair<>(x-1,y+1));
							this.checkerBoardShadowImpl.setDama(x-1, y+1);

						}
					}
				}

			}
		}

		return p;
	}


	public List<Pair<Integer,Integer>> createDama(piecesType t, Pair<Integer, Integer> ev)
	{
		this.checkerBoardImpl.resetRedBorder(); 
		int x=ev.getX();
		int y=ev.getY();
		List<Pair<Integer,Integer>> p= new ArrayList<>();
		int flag=-1;

		if(t==piecesType.BP) 
		{
			if ((ev.getY()!=0 && ev.getY()!=1  && ev.getX()==5)&&(this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.WP ||
					(this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.WD)) && this.checkerBoardShadowImpl.getType(x+2, y-2)==piecesType.E)
			{
				this.checkerBoardImpl.setBorder(ev.getX()+2, ev.getY()-2);
				this.checkerBoardShadowImpl.getEatPiece(x+1,y-1);
				p.add(new Pair<>(x+2,y-2)); 
				flag++;
				this.checkerBoardShadowImpl.setDama(x+2, y-2);

			}
			if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()==5)&&((this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.WP)||
					(this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.WD)) && this.checkerBoardShadowImpl.getType(x+2, y+2)==piecesType.E)
			{				
				this.checkerBoardImpl.setBorder(ev.getX()+2, ev.getY()+2);
				this.checkerBoardShadowImpl.getEatPiece(x+1,y+1);
				p.add(new Pair<>(x+2,y+2)); 
				flag++;
				this.checkerBoardShadowImpl.setDama(x+2, y+2);
			}
			if(flag==-1)
			{
				if ((ev.getY()!=0 && ev.getX()==6 )&&(this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.E))
				{
					this.checkerBoardImpl.setBorder(ev.getX()+1, ev.getY()-1);
					this.checkerBoardShadowImpl.getEatPiece(-1,-1);
					p.add(new Pair<>(x+1,y-1)); 
					this.checkerBoardShadowImpl.setDama(x+1, y-1);

				}
				if((ev.getY()!=7 && ev.getX()==6)&&(this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.E))
				{				
					this.checkerBoardImpl.setBorder(ev.getX()+1, ev.getY()+1);
					this.checkerBoardShadowImpl.getEatPiece(-1,-1);
					p.add(new Pair<>(x+1,y+1)); 
					this.checkerBoardShadowImpl.setDama(x+1, y+1);
				}
				//x=5 and i can move one step, but i can't set the Dama
				if((ev.getY()!=7 && ev.getX()==5)&&(this.checkerBoardShadowImpl.getType(x+1, y+1)==piecesType.E))
				{				
					this.checkerBoardImpl.setBorder(ev.getX()+1, ev.getY()+1);
					this.checkerBoardShadowImpl.getEatPiece(-1,-1);
					p.add(new Pair<>(x+1,y+1)); 
					this.checkerBoardShadowImpl.setDama(-1, -1);
				}
				if ((ev.getY()!=0 && ev.getX()==5 )&&(this.checkerBoardShadowImpl.getType(x+1, y-1)==piecesType.E))
				{
					this.checkerBoardImpl.setBorder(ev.getX()+1, ev.getY()-1);
					this.checkerBoardShadowImpl.getEatPiece(-1,-1);
					p.add(new Pair<>(x+1,y-1)); 
					this.checkerBoardShadowImpl.setDama(-1, -1);

				}

			}
		}else
			if(t==piecesType.WP) 
			{
				if ((ev.getY()!=0 && ev.getY()!=1  && ev.getX()==2 )&&(this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.BP
						||this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.BD) && this.checkerBoardShadowImpl.getType(x-2, y-2)==piecesType.E)
				{
					this.checkerBoardImpl.setBorder(ev.getX()-2, ev.getY()-2);
					this.checkerBoardShadowImpl.getEatPiece(x-1,y-1);
					p.add(new Pair<>(x-2,y-2)); 
					flag++;
					this.checkerBoardShadowImpl.setDama(x-2, y-2);

				}
				if ((ev.getY()!=7 && ev.getY()!=6 && ev.getX()==2)&&(this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.BP
						||this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.BD) && this.checkerBoardShadowImpl.getType(x-2, y+2)==piecesType.E)
				{
					this.checkerBoardImpl.setBorder(ev.getX()-2, ev.getY()+2);
					this.checkerBoardShadowImpl.getEatPiece(x-1,y+1);
					p.add(new Pair<>(x-2,y+2)); 
					flag++;
					this.checkerBoardShadowImpl.setDama(x-2, y+2);

				}
				if(flag==-1) 
				{
					if ((ev.getY()!=0 && ev.getX()==1)&&(this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.E))
					{
						this.checkerBoardImpl.setBorder(ev.getX()-1, ev.getY()-1);
						this.checkerBoardShadowImpl.getEatPiece(-1,-1);
						p.add(new Pair<>(x-1,y-1)); 
						this.checkerBoardShadowImpl.setDama(x-1, y-1);

					}
					if((ev.getY()!=7 && ev.getX()==1)&&(this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.E))
					{				
						this.checkerBoardImpl.setBorder(ev.getX()-1, ev.getY()+1);
						this.checkerBoardShadowImpl.getEatPiece(-1,-1);
						p.add(new Pair<>(x-1,y+1)); 
						this.checkerBoardShadowImpl.setDama(x-1, y+1);
					}

					if ((ev.getY()!=0 && ev.getX()==2)&&(this.checkerBoardShadowImpl.getType(x-1, y-1)==piecesType.E))
					{
						this.checkerBoardImpl.setBorder(ev.getX()-1, ev.getY()-1);
						this.checkerBoardShadowImpl.getEatPiece(-1,-1);
						p.add(new Pair<>(x-1,y-1)); 
						this.checkerBoardShadowImpl.setDama(-1, -1);

					}
					if((ev.getY()!=7 && ev.getX()==2)&&(this.checkerBoardShadowImpl.getType(x-1, y+1)==piecesType.E))
					{				
						this.checkerBoardImpl.setBorder(ev.getX()-1, ev.getY()+1);
						this.checkerBoardShadowImpl.getEatPiece(-1,-1);
						p.add(new Pair<>(x-1,y+1)); 
						this.checkerBoardShadowImpl.setDama(-1, -1);
					}
				}
			}
		return p;
	}



	/**
	 * Update the checkerBoardImpl with pieces taken from checkerBoardShadowImpl
	 */
	public void updateCheckerBoard() 
	{
		for (int r=0; r<DIMENSION; r++)
		{
			for (int c=0; c<DIMENSION; c++)
			{

				this.checkerBoardImpl.setPieces(r, c, this.checkerBoardShadowImpl.getType(r, c));

			}
		}
	}
}
