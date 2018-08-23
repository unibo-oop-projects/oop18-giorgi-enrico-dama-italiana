package controller;

import view.CheckerBoard;

public class Controller {
	private CheckerBoard checkerBoard;
	public void startGame() {
		new CheckerBoard(8,8);
	
	}

}
