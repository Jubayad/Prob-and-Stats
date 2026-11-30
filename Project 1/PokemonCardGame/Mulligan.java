import java.util.Collections;

public class Mulligan{

 
    //Makes a class that checks if the starting hand has any pokemon cards. If the player has no pokemon cards, then the hand will be put into the deck, shuffled, and redrawn a new starting hand. This will repeat itself until you have a pokemon card in the starting hand.
    public boolean checkMulligan(Player player, Deck playerDeck){
        for(Card card : player.getHand()){                          //Goes through the players hand for every card.
            if (card instanceof PokemonCard){                       //If there's a card that is a Pokemon card.
                return false;                                       //No mulligan since there is a pokemon card in hand.
            }
        }

        System.out.println("There are no Pokemon cards in your starting hand, Mulligan occurred. Cards in hand will be put back in the deck. Reshuffling and redrawing.");

        playerDeck.getDeck().addAll(player.getHand());              //Adds all the current hand cards into the deck.
        player.getHand().clear();                                   //Clears the players hand.
        Collections.shuffle(playerDeck.getDeck());                  //Shuffles the players deck.

        return true;                                                //Mulligan happened, so startingHand will draw 7 new cards.
    }
}



