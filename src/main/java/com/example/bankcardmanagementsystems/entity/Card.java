package com.example.bankcardmanagementsystems.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name = "Cards")
public class Card {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long cardID;

    @Column(unique = true, length = 16)
    private String numberOfCard;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    private CardStatus status;
    private LocalDateTime validityPeriod;
    private BigDecimal balance;

    public Long getCardId() { return cardID; }
    public void setCardId(Long cardId) { this.cardID = cardId; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getNumberOfCard() { return numberOfCard; }
    public void setNumberOfCard(String numberOfCard) { this.numberOfCard = numberOfCard; }

    public CardStatus getStatus() { return status; }
    public void setStatus(CardStatus status) { this.status = status; }

    public LocalDateTime getValidityPeriod() { return validityPeriod; }
    public void setValidityPeriod(LocalDateTime validityPeriod) { this.validityPeriod = validityPeriod; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
}
