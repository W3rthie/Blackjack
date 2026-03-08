public class Dealer extends Player {
    private Card hiddenCard;

    public Dealer(Deck DECK) {
        super();

        setNewHiddenCard(DECK);
    }

    public void setNewHiddenCard(Deck DECK) {
        this.hiddenCard =  DECK.getCARDS().removeLast();

        setSum(getSum() + hiddenCard.getValue());
        setAceCount(getAceCount() + (hiddenCard.isAce() ? 1 : 0));
    }

    public Card getHiddenCard() {
        return hiddenCard;
    }
}
