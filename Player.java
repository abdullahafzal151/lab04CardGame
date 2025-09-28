public class Player{

	private String name;
	private Card hand[] = new Card[13];
	private int cardCount = 0;

	
	public Player(String name){
		this.name = name;
	}
	
	public void addCard(Card card){
		hand[cardCount] = card;
    		cardCount++;
	}
	
	
	public void showHand() {
   		System.out.println("=========="+name + " cards=========");
    		for (int i = 0; i < cardCount; i++) {
        		System.out.println("  " + hand[i]);
    		}
	}
	
	public Card getCard(int index){
		return hand[index];
		
	}
	
	@Override
	public String toString() {
    		return String.format("Player %s (%d cards)", name, cardCount);
}
}