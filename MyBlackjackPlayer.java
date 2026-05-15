// Name: Elise Fremberg
// Computing ID: kae6ja@virginia.edu
// Homework Name: HW4 - Blackjack
// Resources used: https://news.williamhill.com/casino-guides/blackjack-hit-stand/ <-- for black jack strategies that i based my code off of
/*
 * Define a blackjack player by inheriting from the superclass BlackjackPlayer
 *   and implementing the 3 abstract methods.
 */
public class MyBlackjackPlayer extends BlackjackPlayer{

	//change to bet depending on how many chips you have
	@Override
	public int getBet() {
		//more than 1200, bet 25
		if (getChips() > 1200){
			return 25;
		}
		//less than 500 chips, be conservative and bet 5
		else if (getChips() < 500){
			return 5;
		}
		//else bet 10 if you have 500 - 1200 chips
		return 10;
	}

	@Override
	//hit if hand is <= 11
	//if 12 - 16, look at dealer to see if dealer is 7 or higher
	//otherwise stay
	public Move getMove() {
		//get score of players hand
		int myHand = handScore();
		//get dealer card that is up by getVisibleCard in Blackjack Dealer and getRank from card
		int dealerCard = dealer.getVisibleCard().getRank();

		//in blackjack, all face cards count as 10 so we need to reset rank to include that
		if (dealerCard > 10){
			dealerCard = 10;
		}

		//if players hand is <= 11 then always hit
		if (myHand <= 11){
			return Move.HIT;

		}
		//if players hand is >= 17 then always stay
		else if (myHand >= 17){
			return Move.STAY;
		}
		//if hand is between 12 - 16, then look at what dealer has
		else{
			//if dealer has a card up that is 7 or greater, they have a strong hand so player should hit
			if (dealerCard >= 7){
				return Move.HIT;
			}
			//if dealer has lower than 7, player should have a stronger hand so player stays
			else{
				return Move.STAY;
			}
		}
	}

	@Override
	public void handOver(Card[] dealerHand) {
		/**
		 * If you care about looking at the dealer's hand once
		 * the hand is over, then you can do it here. This method
		 * is called automatically after every hand and a copy of the dealer's
		 * final hand is given to you to process. The dealer's hand will be
		 * found in the array of Cards that you pass when the method returns.
		 */
		
	}

	
}
