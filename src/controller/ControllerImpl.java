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
	private CheckerBoardImpl checkerBoard;
	private CheckerBoardShadowImpl checkerBoardShadow;
	List<Pair<Integer,Integer>> piecesIcanEatList = new ArrayList<>();
	
	public void startGame()
	{
		this.checkerBoard = new CheckerBoardImpl(8,8, this);//this è il controller
		this.checkerBoardShadow = new CheckerBoardShadowImpl(this);
		updateCheckerBoard();

	}
	
	/**
	 * 
	 * @param ev event, the current piece clicked on the view with Coordinates
	 */
	public void click(Pair<Integer,Integer> ev)
	{
		int x=ev.getX();
		int y=ev.getY();

		piecesType t = this.checkerBoardShadow.getType(ev.getX(), ev.getY());
		this.turn= this.checkerBoardShadow.getPlayerTurn(t);

		if(turn!=-1) 
		{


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
		}else 
		{
			System.err.println("white piece first");
		}

		updateCheckerBoard();
	}



	public boolean canIEatAgain( int x, int y, playerName color) 	
	{
		Boolean eatAgain=false;

		if (color==playerName.playerBlack && this.checkerBoardShadow.getType(x, y)==piecesType.BD) 

		{
			if((y!=0 && y!=1 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WP 
					|| this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WD) && (this.checkerBoardShadow.getType(x+2, y-2)==piecesType.E))
			{
				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x+2, y-2));
				eatAgain=true;
			}
			if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WP 
					|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
			{
				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x+2, y+2));
				eatAgain=true;

			}
			if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y+1)==piecesType.WP
					|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.WD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
			{

				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x-2, y+2));
				eatAgain=true;

			}
			if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.WP
					|| this.checkerBoardShadow.getType(x-1, y-1)==piecesType.WD) && (this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E))
			{
				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x-2, y-2));
				eatAgain=true;
			}
		} else if(color==playerName.playerWhite && this.checkerBoardShadow.getType(x, y)==piecesType.WD) 
		{

			if((y!=0 && y!=1 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.BP 
					|| this.checkerBoardShadow.getType(x+1, y-1)==piecesType.BD) && (this.checkerBoardShadow.getType(x+2, y-2)==piecesType.E))
			{
				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x+2, y-2));
				eatAgain=true;
			}
			if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.BP 
					|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.BD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
			{
				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x+2, y+2));
				eatAgain=true;
			}
			if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BP
					|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
			{

				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x-2, y+2));
				eatAgain=true;
			}
			if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BP
					|| this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E))
			{
				this.piecesIcanEatList .add(new Pair<Integer, Integer>(x-2, y-2));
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
					this.piecesIcanEatList .add(new Pair<Integer, Integer>(x+2, y-2));
					eatAgain=true;

				}
			}
			if ((this.checkerBoardShadow.getType(x, y)==piecesType.BP) && color==playerName.playerBlack)
			{
				if((y!=7 && y!=6 && x!=6 && x!=7) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WP 
						|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
				{
					this.piecesIcanEatList .add(new Pair<Integer, Integer>(x+2, y+2));
					eatAgain=true;

				}
			}
			if((this.checkerBoardShadow.getType(x, y)==piecesType.WP) && color==playerName.playerWhite)
			{
				if((y!=0 && y!=1 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BP
						|| this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E))
				{

					this.piecesIcanEatList .add(new Pair<Integer, Integer>(x-2, y-2));
					eatAgain=true;

				}
			}

			if((this.checkerBoardShadow.getType(x, y)==piecesType.WP) && color==playerName.playerWhite)
			{
				if((y!=7 && y!=6 && x!=0  && x!=1) && (this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BP
						|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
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


	public List<Pair<Integer,Integer>> availableRedChoices(piecesType t, Pair<Integer,Integer> ev)  {

		int flagBlack=-1;
		int flagWhite=-1;
		this.checkerBoard.resetRedBorder(); 
		int x=ev.getX();
		int y=ev.getY();
		List<Pair<Integer,Integer>> p= new ArrayList<>();

		//se ho qualcosa da mangiare e le coordinate del pezzo che vorrei nuovere non sono quelle del pezzo che deve mangiare, allora do errore e non continuo
		if (this.checkerBoardShadow.getMustEatPiece()!=null && this.checkerBoardShadow.getMustEatPiece()!=ev)
		{
			/*	//System.err.println("devi mangiare1");
		for(int i=0; i<this.piecesIcanEatList.size();i++) {
		   System.out.println("piecesIcanEatList:"+this.piecesIcanEatList.get(i));
		}*/

			System.err.println("devi mangiare1");
			p.addAll(piecesIcanEatList);
			//return  p.addAll(this.piecesIcanEatList);
		}
		if (!getPiecesPriorityToEat(this.checkerBoardShadow.getPlayerColor()).isEmpty() && 
				!getPiecesPriorityToEat(this.checkerBoardShadow.getPlayerColor()).contains(new Pair<Integer, Integer>(x, y)))
		{
			System.err.println("devi mangiare2");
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
							this.checkerBoardShadow.getEatPiece(x+1,y-1);
							flagBlack++;
							p.add(new Pair<>(x+2,y-2));
							//System.out.println("prova 1");

						} if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=6 && ev.getX()!=7 ) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WP 
								|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
						{
							this.checkerBoard.setBorder(ev.getX()+2, ev.getY()+2);
							this.checkerBoardShadow.getEatPiece(x+1,y+1);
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
									this.checkerBoardShadow.getEatPiece(-1,-1);
									p.add(new Pair<>(x+1,y-1)); 
								}
							}//destra
							if(ev.getY()!=7  && ev.getX()!=7 &&  ev.getX()!=6 ) 
							{ //right
								if(this.checkerBoardShadow.getType(x+1, y+1)==piecesType.E ) 
								{ //

									this.checkerBoard.setBorder(ev.getX()+1, ev.getY()+1);
									this.checkerBoardShadow.getEatPiece(-1,-1);
									p.add(new Pair<>(x+1,y+1));
								}
							}
						}
					}
				}
			} 	//white pieces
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
							this.checkerBoardShadow.getEatPiece(x-1,y-1);
							p.add(new Pair<>(x-2,y-2));
							flagWhite++;


						}
						if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=0  && ev.getX()!=1 && ev.getX()!=2) && 
								(this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BP
								|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
						{

							this.checkerBoard.setBorder(ev.getX()-2, ev.getY()+2);
							this.checkerBoardShadow.getEatPiece(x-1,y+1);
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
									this.checkerBoardShadow.getEatPiece(-1,-1);
									p.add(new Pair<>(x-1,y-1)); //dava un errore strano se non sovrascrivo

								}
							}
							if(ev.getY()!=7 && ev.getX()!=0 &&ev.getX()!=1 ) 
							{  //right
								if(this.checkerBoardShadow.getType(x-1, y+1)==piecesType.E)
								{

									this.checkerBoard.setBorder(ev.getX()-1, ev.getY()+1);
									this.checkerBoardShadow.getEatPiece(-1,-1);
									p.add(new Pair<>(x-1,y+1));

								}
							}
						}
					}
				}
			}
		}
		/*	for(int i=0;i<p.size();i++) {
			System.out.println("Controller: "+p.get(i).toString());
		}
		 */
		return p;

	}


	public List<Pair<Integer,Integer>> DamaRoute(piecesType t, Pair<Integer, Integer> ev)
	{
		int flagEatBlack=-1;
		this.checkerBoard.resetRedBorder(); 
		int x=ev.getX();
		int y=ev.getY();
		List<Pair<Integer,Integer>> p= new ArrayList<>();

		if (!getPiecesPriorityToEat(this.checkerBoardShadow.getPlayerColor()).isEmpty() && 
				!getPiecesPriorityToEat(this.checkerBoardShadow.getPlayerColor()).contains(new Pair<Integer, Integer>(x, y)))
		{
			System.err.println("devi mangiare");
			return p;
		}
		if(this.checkerBoardShadow.getPlayerColor()==playerName.playerBlack) 
		{	
			if(t==piecesType.BD) 
			{	
				if((ev.getY()!=0 && ev.getY()!=1 && ev.getX()!=6 && ev.getX()!=7) && (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WP 
						|| this.checkerBoardShadow.getType(x+1, y-1)==piecesType.WD) && (this.checkerBoardShadow.getType(x+2, y-2)==piecesType.E))
				{
					this.checkerBoard.setBorder(ev.getX()+2, ev.getY()-2);
					this.checkerBoardShadow.getEatPiece(x+1,y-1);
					p.add(new Pair<>(x+2,y-2));
					this.checkerBoardShadow.setDama(x+2, y-2);
					flagEatBlack++;

				} 
				if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=6 && ev.getX()!=7) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WP 
						|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
				{
					this.checkerBoard.setBorder(ev.getX()+2, ev.getY()+2);
					this.checkerBoardShadow.getEatPiece(x+1,y+1);
					p.add(new Pair<>(x+2,y+2));
					flagEatBlack++;
					this.checkerBoardShadow.setDama(x+2, y+2);

				} 
				if((ev.getY()!=0 && ev.getY()!=1 && ev.getX()!=0  && ev.getX()!=1)
						&& (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.WP || this.checkerBoardShadow.getType(x-1, y-1)==piecesType.WD) 
						&& (this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E))
				{
					this.checkerBoard.setBorder(ev.getX()-2, ev.getY()-2);
					this.checkerBoardShadow.getEatPiece(x-1,y-1);
					p.add(new Pair<>(x-2,y-2));
					this.checkerBoardShadow.setDama(x-2, y-2);
					flagEatBlack++;



				}
				if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=0  && ev.getX()!=1) && (this.checkerBoardShadow.getType(x-1, y+1)==piecesType.WP
						|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.WD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
				{
					this.checkerBoard.setBorder(ev.getX()-2, ev.getY()+2);
					this.checkerBoardShadow.getEatPiece(x-1,y+1);
					p.add(new Pair<>(x-2,y+2));
					this.checkerBoardShadow.setDama(x-2, y+2);
					flagEatBlack++;


				} 
				if(flagEatBlack==-1) 
				{
					if(ev.getY()!=7  && ev.getX()!=7) 
					{ 
						if(this.checkerBoardShadow.getType(x+1, y+1)==piecesType.E ) 
						{ 
							this.checkerBoard.setBorder(ev.getX()+1, ev.getY()+1);
							p.add(new Pair<>(x+1,y+1));
							this.checkerBoardShadow.setDama(+1, y+1);
						}
					}

					if(ev.getY()!=0 && ev.getX()!=7) //pezzo nerooo
					{ 
						if (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.E) 
						{

							this.checkerBoard.setBorder(ev.getX()+1, ev.getY()-1);
							p.add(new Pair<>(x+1,y-1));
							this.checkerBoardShadow.setDama(x+1, y-1);
						}
					}
					if(ev.getY()!=0 && ev.getX()!=0 )
					{ 
						if (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.E) 
						{
							this.checkerBoard.setBorder(ev.getX()-1, ev.getY()-1);
							p.add(new Pair<>(x-1,y-1));
							this.checkerBoardShadow.setDama(x-1, y-1);

						}
					}
					if(ev.getY()!=7 && ev.getX()!=0) 
					{  
						if(this.checkerBoardShadow.getType(x-1, y+1)==piecesType.E)
						{
							this.checkerBoard.setBorder(ev.getX()-1, ev.getY()+1);
							p.add(new Pair<>(x-1,y+1));
							this.checkerBoardShadow.setDama(x-2, y+2);

						}
					}
				}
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
					this.checkerBoardShadow.getEatPiece(x+1,y-1);
					p.add(new Pair<>(x+2,y-2));
					this.checkerBoardShadow.setDama(x+2, y-2);
					flagEatBlack++;

				} 
				if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=6 && ev.getX()!=7) && (this.checkerBoardShadow.getType(x+1, y+1)==piecesType.BP 
						|| this.checkerBoardShadow.getType(x+1, y+1)==piecesType.BD)&& (this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E))
				{
					this.checkerBoard.setBorder(ev.getX()+2, ev.getY()+2);
					this.checkerBoardShadow.getEatPiece(x+1,y+1);
					p.add(new Pair<>(x+2,y+2));
					this.checkerBoardShadow.setDama(x+2, y+2);
					flagEatBlack++;
				}

				if((ev.getY()!=0 && ev.getY()!=1 && ev.getX()!=0  && ev.getX()!=1)
						&& (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BP || this.checkerBoardShadow.getType(x-1, y-1)==piecesType.BD) 
						&& (this.checkerBoardShadow.getType(x-2, y-2)==piecesType.E))
				{
					this.checkerBoard.setBorder(ev.getX()-2, ev.getY()-2);
					this.checkerBoardShadow.getEatPiece(x-1,y-1);
					p.add(new Pair<>(x-2,y-2));
					this.checkerBoardShadow.setDama(x-2, y-2);
					flagEatBlack++;

				}
				if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()!=0  && ev.getX()!=1) && (this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BP
						|| this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BD) && (this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E))
				{
					this.checkerBoard.setBorder(ev.getX()-2, ev.getY()+2);
					this.checkerBoardShadow.getEatPiece(x-1,y+1);
					p.add(new Pair<>(x-2,y+2));
					this.checkerBoardShadow.setDama(x-2, y+2);
					flagEatBlack++;

				} 

				if(flagEatBlack==-1) 
				{
					if(ev.getY()!=7  && ev.getX()!=7) 
					{ 
						if(this.checkerBoardShadow.getType(x+1, y+1)==piecesType.E ) 
						{ 
							this.checkerBoard.setBorder(ev.getX()+1, ev.getY()+1);
							p.add(new Pair<>(x+1,y+1));
							this.checkerBoardShadow.setDama(x+1, y+1);
						}
					}

					if(ev.getY()!=0 && ev.getX()!=7) 
					{ 
						if (this.checkerBoardShadow.getType(x+1, y-1)==piecesType.E) 
						{

							this.checkerBoard.setBorder(ev.getX()+1, ev.getY()-1);
							p.add(new Pair<>(x+1,y-1)); 
							this.checkerBoardShadow.setDama(x+1, y-1);
						}
					}
					if(ev.getY()!=0 && ev.getX()!=0 )
					{ 
						if (this.checkerBoardShadow.getType(x-1, y-1)==piecesType.E) 
						{
							this.checkerBoard.setBorder(ev.getX()-1, ev.getY()-1);
							p.add(new Pair<>(x-1,y-1));
							this.checkerBoardShadow.setDama(x-1, y-1);

						}
					}
					if(ev.getY()!=7 && ev.getX()!=0) 
					{  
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


	public List<Pair<Integer,Integer>> createDama(piecesType t, Pair<Integer, Integer> ev)
	{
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
				this.checkerBoardShadow.getEatPiece(x+1,y-1);
				p.add(new Pair<>(x+2,y-2)); 
				flag++;
				this.checkerBoardShadow.setDama(x+2, y-2);

			}
			if((ev.getY()!=7 && ev.getY()!=6 && ev.getX()==5)&&((this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WP)||
					(this.checkerBoardShadow.getType(x+1, y+1)==piecesType.WD)) && this.checkerBoardShadow.getType(x+2, y+2)==piecesType.E)
			{				
				this.checkerBoard.setBorder(ev.getX()+2, ev.getY()+2);
				this.checkerBoardShadow.getEatPiece(x+1,y+1);
				p.add(new Pair<>(x+2,y+2)); 
				flag++;
				this.checkerBoardShadow.setDama(x+2, y+2);
			}
			if(flag==-1)
			{
				if ((ev.getY()!=0 && ev.getX()==6 )&&(this.checkerBoardShadow.getType(x+1, y-1)==piecesType.E))
				{
					this.checkerBoard.setBorder(ev.getX()+1, ev.getY()-1);
					this.checkerBoardShadow.getEatPiece(-1,-1);
					p.add(new Pair<>(x+1,y-1)); 
					this.checkerBoardShadow.setDama(x+1, y-1);

				}
				if((ev.getY()!=7 && ev.getX()==6)&&(this.checkerBoardShadow.getType(x+1, y+1)==piecesType.E))
				{				
					this.checkerBoard.setBorder(ev.getX()+1, ev.getY()+1);
					this.checkerBoardShadow.getEatPiece(-1,-1);
					p.add(new Pair<>(x+1,y+1)); 
					this.checkerBoardShadow.setDama(x+1, y+1);
				}
				//x=5 and i can move one step, but i can't set the Dama
				if((ev.getY()!=7 && ev.getX()==5)&&(this.checkerBoardShadow.getType(x+1, y+1)==piecesType.E))
				{				
					this.checkerBoard.setBorder(ev.getX()+1, ev.getY()+1);
					this.checkerBoardShadow.getEatPiece(-1,-1);
					p.add(new Pair<>(x+1,y+1)); 
					this.checkerBoardShadow.setDama(-1, -1);
				}
				if ((ev.getY()!=0 && ev.getX()==5 )&&(this.checkerBoardShadow.getType(x+1, y-1)==piecesType.E))
				{
					this.checkerBoard.setBorder(ev.getX()+1, ev.getY()-1);
					this.checkerBoardShadow.getEatPiece(-1,-1);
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
					this.checkerBoardShadow.getEatPiece(x-1,y-1);
					p.add(new Pair<>(x-2,y-2)); 
					flag++;
					this.checkerBoardShadow.setDama(x-2, y-2);

				}
				if ((ev.getY()!=7 && ev.getY()!=6 && ev.getX()==2)&&(this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BP
						||this.checkerBoardShadow.getType(x-1, y+1)==piecesType.BD) && this.checkerBoardShadow.getType(x-2, y+2)==piecesType.E)
				{
					this.checkerBoard.setBorder(ev.getX()-2, ev.getY()+2);
					this.checkerBoardShadow.getEatPiece(x-1,y+1);
					p.add(new Pair<>(x-2,y+2)); 
					flag++;
					this.checkerBoardShadow.setDama(x-2, y+2);

				}
				if(flag==-1) 
				{
					if ((ev.getY()!=0 && ev.getX()==1)&&(this.checkerBoardShadow.getType(x-1, y-1)==piecesType.E))
					{
						this.checkerBoard.setBorder(ev.getX()-1, ev.getY()-1);
						this.checkerBoardShadow.getEatPiece(-1,-1);
						p.add(new Pair<>(x-1,y-1)); 
						this.checkerBoardShadow.setDama(x-1, y-1);

					}
					if((ev.getY()!=7 && ev.getX()==1)&&(this.checkerBoardShadow.getType(x-1, y+1)==piecesType.E))
					{				
						this.checkerBoard.setBorder(ev.getX()-1, ev.getY()+1);
						this.checkerBoardShadow.getEatPiece(-1,-1);
						p.add(new Pair<>(x-1,y+1)); 
						this.checkerBoardShadow.setDama(x-1, y+1);
					}

					if ((ev.getY()!=0 && ev.getX()==2)&&(this.checkerBoardShadow.getType(x-1, y-1)==piecesType.E))
					{
						this.checkerBoard.setBorder(ev.getX()-1, ev.getY()-1);
						this.checkerBoardShadow.getEatPiece(-1,-1);
						p.add(new Pair<>(x-1,y-1)); 
						this.checkerBoardShadow.setDama(-1, -1);

					}
					if((ev.getY()!=7 && ev.getX()==2)&&(this.checkerBoardShadow.getType(x-1, y+1)==piecesType.E))
					{				
						this.checkerBoard.setBorder(ev.getX()-1, ev.getY()+1);
						this.checkerBoardShadow.getEatPiece(-1,-1);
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
	public void updateCheckerBoard() 
	{
		for (int r=0; r<DIMENSION; r++)
		{
			for (int c=0; c<DIMENSION; c++)
			{

				this.checkerBoard.SetPieces(r, c, this.checkerBoardShadow.getType(r, c));

			}
		}
	}
}
