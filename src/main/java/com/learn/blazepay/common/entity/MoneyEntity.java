package com.learn.blazepay.common.entity;


import jakarta.persistence.Embeddable;

@Embeddable
public class MoneyEntity {

    private final int amountInUnits;
    private final String currency;

    private MoneyEntity(int amountInUnits, String currency) {
        this.amountInUnits = amountInUnits;
        this.currency = currency;
    }

    public static MoneyEntity of(int amountInUnits, String currency) {
        return new MoneyEntity(amountInUnits, currency);
    }
    public static MoneyEntity inr(int amountInUnits) {
        return new MoneyEntity(amountInUnits, "INR");
    }
    public MoneyEntity add(MoneyEntity other) {
        if(!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException(String.format("Cannot add Money entities with different currency %s", this.currency));
        }
        return new MoneyEntity(amountInUnits + other.amountInUnits, currency);
    }

    public MoneyEntity sub(MoneyEntity other) {
        if(!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException(String.format("Cannot sub Money entities with different currency %s", this.currency));
        }
        return new MoneyEntity(amountInUnits - other.amountInUnits, currency);
    }
}
