package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Wallet {
    private String color;
    private int weight;
    private List<Card> cards;
    private String brand;
    private double balance;
    private boolean lost;

    public Wallet(String color, int weight, String brand) {
        this.color = color;
        this.weight = weight;
        this.brand = brand;
        this.cards = new ArrayList<>();
        this.balance = 0.0;
        this.lost = false;
    }

    public double withdrawalMoney(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        if (amount > this.balance) {
            throw new IllegalStateException("Solde insuffisant. Solde actuel: " + this.balance);
        }
        this.balance -= amount;

        return this.balance;
    }

    public double addMoney(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        this.balance += amount;

        return this.balance;
    }

    public Card addCard(Card card) {
        if (card == null) {
            throw new IllegalArgumentException("La carte ne peut pas être null");
        }
        if (this.cards.contains(card)) {
            throw new IllegalStateException("Cette carte existe déjà dans le portefeuille");
        }
        this.cards.add(card);

        return card;
    }

    public Card removeCard(Card card) {
        if (card == null) {
            throw new IllegalArgumentException("La carte ne peut pas être null");
        }
        boolean removed = this.cards.remove(card);
        if (!removed) {
            throw new IllegalStateException("Carte non trouvée dans le portefeuille");
        }

        return card;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public List<Card> getCards() {
        return cards;
    }

    public void setCards(List<Card> cards) {
        this.cards = cards;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public boolean isLost() {
        return lost;
    }

    public void setLost(boolean lost) {
        this.lost = lost;
    }
}
