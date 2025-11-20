package W6;

public class App {

	public static void main(String[] args) {
		
		//instantiate a deck 
		Deck newDeck = new Deck(); 
		
		//instantiate 2 new players
		Player p1 = new Player("Lawson");
		Player p2 = new Player("Plant");

		//shuffle the deck
		System.out.println(newDeck.toString());
		newDeck.shuffle();
		System.out.println(newDeck.toString()); 
		
		//each player drawing cards 
		for (int i = 0; i < 26; i++) {
		  p1.draw(newDeck);
		  p2.draw(newDeck);
		  
		} 
		//Comparing values and changing scores 
		int p1Value, p2Value;
		
		for (int i = 0; i < 26; i++) {
		System.out.println("round " + (i+1));
		p1Value = p1.flip().getValue();
		
		p2Value = p2.flip().getValue(); 
		
		if (p1Value > p2Value) { 
		 p1.incrementScore();
		 System.out.println(p1.getName() + " wins this round");
		 
		}
		
		else if (p2Value > p1Value) {
			 p2.incrementScore();
			 System.out.println(p2.getName() + " wins this round");
		}
		
		else {
		    System.out.println("Draw");
		} 
		System.out.println("Score - " + p1.getName() + ": " + p1.getScore() + " " + p2.getName() + ": " + p2.getScore() + "\n");
	}
	
	//final game
	System.out.println("Final Score -" + p1.getName() + ": " + p1.getScore() + " " + p2.getName() + ": " + p2.getScore() + "\n");
	if (p1.getScore() > p2.getScore()) { 
	System.out.println(p1.getName() + " wins the game!");
	
	}
	else if (p2.getScore() > p1.getScore()) {
		System.out.println(p2.getName() + " wins the game!"); 
	}
	else {
		System.out.println("The game is a draw!");
	}
}

}