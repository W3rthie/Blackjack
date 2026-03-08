import javax.swing.*;

public class Blackjack {
    private final Deck DECK = new Deck();
    private final Dealer DEALER = new Dealer(DECK);
    private final Player PLAYER = new Player();
    private final Window WINDOW = new Window(DEALER, PLAYER, DECK);

    public Blackjack() {
        DECK.shuffle();
        DEALER.addToHAND(DECK.drawCard());

        for (int index = 0; index < 2; index++) {
            PLAYER.addToHAND(DECK.drawCard());
        }
    }
}
