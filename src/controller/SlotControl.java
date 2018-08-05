package controller;

public class SlotControl
{
	//istanze
	public int riga;
	public int colonna;

	//costruttore
	public SlotControl(int r, int c) { riga = r; colonna = c; }


	// Controlla se due caselle sono la stessa, cioe' hanno
	// uguale riga e colonna
	public static boolean stessa(SlotControl c1, SlotControl c2)
	{ 
		return ((c1.riga==c2.riga) && (c1.colonna==c2.colonna)); 
		}  

}
