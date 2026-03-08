import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class Window implements KeyListener {
    private final int CARD_WIDTH = 110;
    private final int CARD_HEIGHT = 154;

    private final JFrame FRAME = new JFrame("Blackjack");
    private final JPanel BUTTON_PANEL = new JPanel();
    private final JButton HIT_BUTTON = new JButton("Hit");
    private final JButton STAY_BUTTON = new JButton("Stay");

    private final Dealer DEALER;
    private final Player PLAYER;
    private final Deck DECK;

    private final JPanel GAME_PANEL = new JPanel() {
        @Override
        public void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);

            try {
                Image hiddenCardImage = new ImageIcon(getClass().getResource("./cards/BACK.png")).getImage();

                if (!STAY_BUTTON.isEnabled()) {
                    hiddenCardImage = new ImageIcon(getClass().getResource(DEALER.getHiddenCard().getImagePath())).getImage();
                }

                graphics.drawImage(hiddenCardImage, 20, 20, CARD_WIDTH, CARD_HEIGHT, null);
                drawHands(graphics);
                drawResult(graphics);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    private void drawResult(Graphics graphics) {
        if (!STAY_BUTTON.isEnabled()) {
            String message = "";

            if (PLAYER.getSum() > 21) {
                message = "You loose!";
            } else if (DEALER.getSum() > 21) {
                message = "You win!";
            } else if (PLAYER.getSum() == DEALER.getSum()) {
                message = "Tie!";
            } else if (PLAYER.getSum() > DEALER.getSum()) {
                message = "You win!";
            } else if (PLAYER.getSum() < DEALER.getSum()) {
                message = "You loose!";
            }

            message = message + " [R]";

            graphics.setFont(new Font("Arial", Font.PLAIN, 30));
            graphics.setColor(Color.WHITE);
            graphics.drawString(message, 200, 250);
        }
    }

    private void drawHands(Graphics graphics) {
        ArrayList<Card> dealerHand = DEALER.getHAND();

        for (int index = 0; index < dealerHand.size(); index++) {
            Card card = dealerHand.get(index);
            Image cardImage = new ImageIcon(getClass().getResource(card.getImagePath())).getImage();

            graphics.drawImage(cardImage, CARD_WIDTH + 25 + (CARD_WIDTH + 5) * index, 20, CARD_WIDTH, CARD_HEIGHT, null);
        }

        ArrayList<Card> playerHand = PLAYER.getHAND();

        for (int index = 0; index < playerHand.size(); index++) {
            Card card = playerHand.get(index);
            Image cardImage = new ImageIcon(getClass().getResource(card.getImagePath())).getImage();

            graphics.drawImage(cardImage, 20 + (CARD_WIDTH + 5) * index, 320, CARD_WIDTH, CARD_HEIGHT, null);
        }
    }

    public Window(Dealer DEALER, Player PLAYER, Deck DECK) {
        this.DEALER = DEALER;
        this.PLAYER = PLAYER;
        this.DECK = DECK;

        FRAME.setSize(600, 600);
        FRAME.setLocationRelativeTo(null);
        FRAME.setResizable(false);
        FRAME.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GAME_PANEL.setLayout(new BorderLayout());
        GAME_PANEL.setBackground(new Color(53, 101, 77));
        FRAME.add(GAME_PANEL);

        HIT_BUTTON.setFocusable(false);
        BUTTON_PANEL.add(HIT_BUTTON);
        STAY_BUTTON.setFocusable(false);
        BUTTON_PANEL.add(STAY_BUTTON);
        FRAME.add(BUTTON_PANEL, BorderLayout.SOUTH);

        HIT_BUTTON.addActionListener(actionEvent -> {
            PLAYER.addToHAND(DECK.drawCard());

            if (PLAYER.reduceAce() > 21) {
                HIT_BUTTON.setEnabled(false);
            }

            GAME_PANEL.repaint();
        });

        STAY_BUTTON.addActionListener(actionEvent -> {
            HIT_BUTTON.setEnabled(false);
            STAY_BUTTON.setEnabled(false);

            while (DEALER.getSum() < 17) {
                DEALER.addToHAND(DECK.drawCard());
            }

            GAME_PANEL.repaint();
        });

        GAME_PANEL.repaint();
        FRAME.setFocusable(true);
        FRAME.addKeyListener(this);
        FRAME.setVisible(true);
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {

    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {

    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyChar() == 'r') {
            FRAME.dispose();

            new Blackjack();
        }
    }
}
