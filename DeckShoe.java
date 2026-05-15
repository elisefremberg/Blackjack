// Name: Elise Fremberg
// Computing ID: kae6ja@virginia.edu
// Homework Name: HW4 - Blackjack
// Resources used: None
/**
 * A stack of more than one deck of cards used in a casino game
 *
 */
public class DeckShoe {

    //An array of decks of cards that comprise this multi-deck.
    private Deck[] decks;

    //variable to hold the index of the current card we consider to be the top card we are dealing
    private int currentTop;
    //variable to keep track which of the three decks we are on
    private int currentDeck;
    //variable to keep track of how many cards are remaining
    private int cardsRemaining;


    //Constructor: instantiates the number of decks specified and adds them to the list of decks
    public DeckShoe(int numDecks) {
        //creates new array of Decks that the length is given by numDecks
        decks = new Deck[numDecks];
        //goes through each index in array and give it a new shuffled Deck from the constructor in Deck class
        for (int i = 0; i < numDecks; i++) {
            decks[i] = new Deck();
        }
        //give the other instance variables a default value
        currentTop = 0;
        currentDeck = 0;
        cardsRemaining = numDecks * 52;
    }


    //Deals the top card from the stack of decks and returns that Card.
    //You can implement this several ways, as long as it correctly deals a card from one of the decks.
    //Important: if you've dealt the last card in all the decks, you'll want to reshuffle all the decks and start over again
    public Card dealTopCard() {
        //check if all the cards have been dealt before dealing
        //if there are no more cards remaining then restore the deck to reshuffle the decks and start over
        if (cardsRemaining == 0){
            restoreDecks();
            }

        //checks if you are entering a new deck (picking 52 card)
        if (currentTop >= 52){
            //if you are, resets top to 0 and increments current Deck
            currentTop = 0;
            currentDeck++;
        }

        //to deal top card, increment currentTop and keep track of cards remaining be decrementing
        currentTop++;
        cardsRemaining--;

        //return the Card value of the top value
        Card topDealt = decks[currentDeck].dealTopCard();
        return topDealt;
    }


    //Reshuffles all of the decks and resets all of the decks to hv 52 cards again
    protected void restoreDecks() {
        //goes through each deck and restocks it from Deck class
        for (int i = 0; i < decks.length; i++) {
            decks[i].restockDeck();
        }

        //reset the instance variables back to their default variables
        currentTop = 0;
        currentDeck = 0;
        cardsRemaining = decks.length * 52;
    }


    //returns the number of cards left to be dealt in the entire stack of cards.
    public int cardsLeft() {
        //just returns the cardsRemaining variable that we keep track of in dealTopCard
        return cardsRemaining;
    }


}
