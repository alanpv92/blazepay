package com.learn.blazepay.common.models;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor
public class MoneyModel {

    @JsonProperty("amount_in_units")
    private  int amountInUnits;
    @JsonProperty("currency")
    private  String currency;

    private MoneyModel(int amountInUnits, String currency) {
        this.amountInUnits = amountInUnits;
        this.currency = currency;
    }

    public static MoneyModel of(int amountInUnits, String currency) {
        return new MoneyModel(amountInUnits, currency);
    }
    public static MoneyModel inr(int amountInUnits) {
        return new MoneyModel(amountInUnits, "INR");
    }
    public MoneyModel add(MoneyModel other) {
        if(!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException(String.format("Cannot add Money entities with different currency %s", this.currency));
        }
        return new MoneyModel(amountInUnits + other.amountInUnits, currency);
    }

    public MoneyModel sub(MoneyModel other) {
        if(!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException(String.format("Cannot sub Money entities with different currency %s", this.currency));
        }
        return new MoneyModel(amountInUnits - other.amountInUnits, currency);
    }
}
