public class Demo{

	public static void main(String[] args){
		
		Deck deck = new Deck();
		deck.display();
		System.out.println("=================After Shuffling================");
		deck.shuffle();
		deck.display();
		System.out.println("=================Playing the game================");

		//System.out.println(deck.draw());	
		
		Game game = new Game();
		game.p1.showHand();
		game.p2.showHand();
		game.p3.showHand();
		game.p4.showHand();
		game.p1.toString();
		game.playCard();
		
		//System.out.println("=================Comparing the cards================");
		//game.compareCard();
		
		//game.showScore();
		System.out.println("============WINNER=============");
		game.displayWinner();
		
		//System.out.println("=======Calling to String=======");
		
		//System.out.println(game.p1.toString());
		//System.out.println(game.p2.toString());
		//System.out.println(game.p3.toString());
		//System.out.println(game.p4.toString());
	
	}


}