public class Game{
	Deck deck = new Deck();
	Player p1 = new Player("Abdullah");
	Player p2 = new Player("Maaz bhai");
	Player p3 = new Player("Kuch bhi");
	Player p4 = new Player("Hitler");
	
	static int p1Score = 0;
	static int p2Score = 0;
	static int p3Score = 0;
	static int p4Score = 0;
	//Card card = new Card();
	static int roundCounter = 0;
	
	public Game(){
		deck.shuffle();
		for(int i = 0; i < 13; i++){
			p1.addCard(deck.draw());
			p2.addCard(deck.draw());
			p3.addCard(deck.draw());
			p4.addCard(deck.draw());
		}
	}
	
	public void playCard(){
		for(int i = 0; i < 13; i++){
			System.out.println("=========Round: "+(i+1)+"===========");
				System.out.println("Player 1 Card is: "+p1.getCard(i));
				System.out.println("Player 2 Card is: "+p2.getCard(i));
				System.out.println("Player 3 Card is: "+p3.getCard(i));
				System.out.println("Player 4 Card is: "+p4.getCard(i));
				compareCard();
				roundCounter++;
		}
	}
	
	public void compareCard(){
		
			int i = roundCounter;
			if (p1.getCard(i).getRank().getValue() > p2.getCard(i).getRank().getValue()
    				&& p1.getCard(i).getRank().getValue() > p3.getCard(i).getRank().getValue()
    				&& p1.getCard(i).getRank().getValue() > p4.getCard(i).getRank().getValue()){
    				
					System.out.println("Player 1 won the round");
					p1Score+=p1.getCard(i).getRank().getValue();
				
			} else if(p2.getCard(i).getRank().getValue() > p1.getCard(i).getRank().getValue()
					&& p2.getCard(i).getRank().getValue() > p3.getCard(i).getRank().getValue()
					&& p2.getCard(i).getRank().getValue() > p4.getCard(i).getRank().getValue()){
						System.out.println("Player 2 won the round");
						p2Score+=p2.getCard(i).getRank().getValue();
						
					} else if(p3.getCard(i).getRank().getValue() > p1.getCard(i).getRank().getValue()
							&& p3.getCard(i).getRank().getValue() > p2.getCard(i).getRank().getValue()
							&& p3.getCard(i).getRank().getValue() > p4.getCard(i).getRank().getValue()){
								System.out.println("Player 3 won the round");
								p3Score+=p3.getCard(i).getRank().getValue();
								
							} else if(p4.getCard(i).getRank().getValue() > p1.getCard(i).getRank().getValue()
									&& p4.getCard(i).getRank().getValue() > p2.getCard(i).getRank().getValue()
									&& p4.getCard(i).getRank().getValue() > p3.getCard(i).getRank().getValue()){
										System.out.println("Player 4 won the round");
										p4Score+=p4.getCard(i).getRank().getValue();
									
									} else{
										System.out.println("Round is tie");
									}
									
					showScore();
					
		
				
		}
		public void showScore(){
			System.out.println("The score of player 1 is: "+p1Score);
			System.out.println("The score of player 2 is: "+p2Score);
			System.out.println("The score of player 3 is: "+p3Score);
			System.out.println("The score of player 4 is: "+p4Score);
		}
		
		public void displayWinner(){
			if(p1Score > p2Score && p1Score > p3Score && p1Score > p4Score){
				System.out.println("Player 1 is the winner of the Game");
				
				} else if (p2Score > p1Score && p2Score > p3Score && p2Score > p4Score){
					System.out.println("Player 2 is the winner of the Game");
					
				} else if (p3Score > p1Score && p3Score > p2Score && p3Score > p4Score){
					System.out.println("Player 3 is the winner of the Game");
					
				} else if (p4Score > p1Score && p4Score > p2Score && p4Score > p3Score){
					System.out.println("Player 4 is the winner of the Game");
				} else{
					System.out.println("Tie hogiyaa");

				}
					
		
		}
	

}