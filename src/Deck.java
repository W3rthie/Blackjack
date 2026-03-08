import java.util.ArrayList;
import java.util.Random;

public class Deck {
    private final ArrayList<Card> CARDS = new ArrayList<>();
    private final Random RANDOM = new Random();

    public Deck() {
        String[] values = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
        char[] types = {'C', 'D', 'H', 'S'};

        for (char type : types) {
            for (String value : values) {
                Card card = new Card(value, type);

                CARDS.add(card);
            }
        }
    }

    public ArrayList<Card> getCARDS() {
        return CARDS;
    }

    public void shuffle() {
        int cardsSize = CARDS.size();

        for (int index = 0; index < cardsSize; index++) {
            int randomIndex = RANDOM.nextInt(1, cardsSize);

            Card currentCard = CARDS.get(index);
            Card randomCard = CARDS.get(randomIndex);

            CARDS.set(index, randomCard);
            CARDS.set(randomIndex, currentCard);
        }
    }

    public Card drawCard() {
        return CARDS.removeLast();
    }
}
