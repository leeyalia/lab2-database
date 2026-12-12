package model;

import java.time.LocalDate;

public class AccessCard {
    private final int cardId;
    private final String cardNumber;
    private final LocalDate issueDate;
    private final LocalDate validDate;

    public AccessCard(int cardId, String cardNumber, LocalDate issueDate, LocalDate validDate) {
        this.cardId = cardId;
        this.cardNumber = cardNumber;
        this.issueDate = issueDate;
        this.validDate = validDate;
    }

    public int getCardId() { return cardId; }
    public String getCardNumber() { return cardNumber; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getValidDate() { return validDate; }

    @Override
    public String toString() {
        return cardNumber + " (valid until " + validDate + ")";
    }
}
