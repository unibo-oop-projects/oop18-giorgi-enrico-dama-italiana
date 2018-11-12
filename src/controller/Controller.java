package controller;

import java.util.List;
import model.CheckerBoardShadow.piecesType;
import model.CheckerBoardShadow.playerName;
import view.Pair;

/**
 * Controller interface
 */
public interface Controller {
	/**
	 * this method initializes  the controller, the view, update the checkerBoard
	 * so the game
	 */
	void startGame();
	/**
	 * start  a new game  after declaring a winner
	 */
	void startNewGame();
	/**
	 * this method contains the logic of the "first click" on current piece, and
	 * the "second click" for select where the piece had to go between the redPath choices
	 * @param ev Coordinates x,y of the piece selected
	 */
	void click(Pair<Integer,Integer> ev);

	/**
	 * The actual piece can eat again?
	 * @param x of the piece selected
	 * @param y of the piece selected
	 * @param color of the player (playerWhite, playerBlack)
	 * @return true if i can i eat again with the piece selected
	 */
	boolean canIEatAgain( int x, int y, playerName color);

	/**
	 * @param color of the player (playerWhite, playerBlack)
	 * @return a list with all the positions(x,y) of the pieces
	 * that can actually eat, based on the color given (playerWhite/playerBlack) 
	 */
	List<Pair<Integer,Integer>> getPiecesPriorityToEat(playerName color);

	/**
	 * @param t actual piece type (WD, BD, BP, WP)
	 * @param ev coordinates of actual piece
	 * @return a list with all red paths coordinates of actual piece
	 */
	List<Pair<Integer,Integer>> availableRedChoices(piecesType t, Pair<Integer,Integer> ev);

	/**
	 * this method deals with the rules of a Dama piece (they can move on every diagonal)
	 * @param t current Dama
	 * @param ev coordinates of current Dama
	 * @return a list of Red Path coordinates where i can move my Dama
	 */
	List<Pair<Integer,Integer>> damaRoute(piecesType t, Pair<Integer, Integer> ev);

	/**
	 * this method deal with the logic of change a  normal piece and create a Dama.
	 * @param t current piece 
	 * @param ev coordinates of current piece 
	 * @return a list of red path coordinates where i can set (or not set) the Dama
	 */
	List<Pair<Integer,Integer>> createDama(piecesType t, Pair<Integer, Integer> ev);

	/**
	 * Update the checkerBoard with pieces taken from checkerBoardShadow
	 */
	void updateCheckerBoard(); 
	

}
