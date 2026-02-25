import java.util.Random;
import java.util.Scanner;
public class CardGame {
    public static final String[] SUITS = {"Hearts", "Diamonds", "Clubs", "Spades"};
    public static final String[] RANKS = {"2", "3", "4", "5", "6", "7", "8", "9", "10",
                                          "Jack", "Queen", "King", "Ace"};
    // Method to initialize deck
    public static String[] initializeDeck() {
        int numOfCards = SUITS.length * RANKS.length;
        String[] deck = new String[numOfCards];
        int index = 0;
        for (String suit : SUITS) {
            for (String rank : RANKS) {
                deck[index++] = rank + " of " + suit;
            }
        }
        return deck;
    }
    // Method to shuffle deck
    public static void shuffleDeck(String[] deck) {
        Random random = new Random();
        for (int i = 0; i < deck.length; i++) {
            int randomCardIndex = i + random.nextInt(deck.length - i);
            String temp = deck[i];
            deck[i] = deck[randomCardIndex];
            deck[randomCardIndex] = temp;
        }
    }
    // Method to distribute cards to players
    public static String[][] distributeCards(String[] deck, int numPlayers, int numCards) {
        String[][] players = new String[numPlayers][numCards];
        int cardIndex = 0;

        for (int i = 0; i < numPlayers; i++) {
            for (int j = 0; j < numCards; j++) {
                players[i][j] = deck[cardIndex++];
            }
        }
        return players;
    }
    // Method to print players' cards
    public static void printPlayersCards(String[][] players) {
        for (int i = 0; i < players.length; i++) {
            System.out.println("Player " + (i + 1) + "'s Cards:");
            for (String card : players[i]) {
                System.out.println("  " + card);
            }
            System.out.println();
        }
    }
    // Main method
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Create deck
        String[] deck = initializeDeck();
        // Shuffle deck
        shuffleDeck(deck);
        // Get player details
        System.out.print("Enter number of players: ");
        int numPlayers = input.nextInt();
        System.out.print("Enter number of cards per player: ");
        int numCards = input.nextInt();
        input.close();
        // Distribute and print cards if possible
        if (numPlayers * numCards <= deck.length) {
            String[][] playersCards = distributeCards(deck, numPlayers, numCards);
            printPlayersCards(playersCards);
        } else {
            System.out.println("Error: Not enough cards to distribute!");
        }
    }
}