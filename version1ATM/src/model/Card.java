package model;

/**
 * Card class - Represents an ATM card
 * Based on class diagram: Card with cardNumber and pin
 */
public class Card {
    private String cardNumber;
    private int pin;

    public Card(String cardNumber, int pin) {
        this.cardNumber = cardNumber;
        this.pin = pin;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public int getPin() {
        return pin;
    }

    @Override
    public String toString() {
        return "Card[" + cardNumber + "]";
    }
}
