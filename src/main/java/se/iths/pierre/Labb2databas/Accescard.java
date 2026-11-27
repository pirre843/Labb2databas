package se.iths.pierre.Labb2databas;

import java.time.LocalDate;

public class Accescard {


    private int accesCardId;
    private String cardNumber;
    private LocalDate validFrom;
    private LocalDate expireDate;
    private Integer personalId;

    public Accescard(int accesCardId, String cardNumber, LocalDate validFrom, LocalDate expireDate, Integer personalId) {
        this.accesCardId = accesCardId;
        this.cardNumber = cardNumber;
        this.validFrom = validFrom;
        this.expireDate = expireDate;
        this.personalId = personalId;

    }

    public String getCardNumber() {
        return cardNumber;
    }

    public Integer getPersonalId() {
        return personalId;

    }
}
