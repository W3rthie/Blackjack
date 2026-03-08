import java.util.ArrayList;

public class Player {
    private final ArrayList<Card> HAND = new ArrayList<>();
    private int sum = 0;
    private int aceCount = 0;

    public Player() {}

    public ArrayList<Card> getHAND() {
        return HAND;
    }

    public void addToHAND(Card card) {
        HAND.add(card);
        sum += card.getValue();
        aceCount += card.isAce() ? 1 : 0;
    }

    public void resetHAND() {
        HAND.clear();
        sum = 0;
        aceCount = 0;
    }

    public int getSum() {
        return sum;
    }

    public void setSum(int sum) {
        this.sum = sum;
    }

    public int getAceCount() {
        return aceCount;
    }

    public void setAceCount(int aceCount) {
        this.aceCount = aceCount;
    }

    public int reduceAce() {
        while (sum > 21 && aceCount > 0) {
            sum -= 10;
            aceCount -= 1;
        }

        return sum;
    }
}
