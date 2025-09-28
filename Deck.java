import java.util.Random;
public class Deck{

	Card cards[] = new Card[52];
	Random rand = new Random();
	static int counter = 0;
	public Deck(){
		Suit suit[] = Suit.values();
		Rank rank[] = Rank.values();
		
		int counter = 0;
		
		for(int i = 0; i < suit.length; i++)
			for(int j = 0; j < rank.length; j++)
				cards[counter++] = new Card(suit[i], rank[j]);
	}
	
	public void display(){
		for(int i = 0; i<52; i++)
			System.out.println(cards[i]);
	
	}
	
	public void shuffle(){
		for(int i = 0; i < 52; i++){
			int num = rand.nextInt(cards.length);
			Card temp = cards[0];
			cards[0] = cards[num];
			cards[num] = temp;
			
			}
			
	}
	
	public Card draw() {
    		if (counter < cards.length) {
        		Card temp = cards[counter];
        		cards[counter] = null;
        		counter++;
        		return temp;
    		}	
    		return null; 
	}
	


}