package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private List<PokeBowl> bowls;

    private List<Additionals> additions;

    private boolean confirmed;

    private BigDecimal total;

    public Order(List<PokeBowl> bowls, List<Additionals> additions, boolean confirmed, BigDecimal total) {
        this.bowls = bowls;
        this.additions = additions;
        this.confirmed = confirmed;
        this.total = total;
    }

    public List<PokeBowl> getBowls() {
        return bowls;
    }

    public void setBowls(List<PokeBowl> bowls) {
        this.bowls = bowls;
    }

    public List<Additionals> getAdditions() {
        return additions;
    }

    public void setAdditions(List<Additionals> additions) {
        this.additions = additions;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public void setConfirmed(boolean confirmed) {
        this.confirmed = confirmed;
    }

    public void addBowl(PokeBowl bowl) {
        this.bowls.add(bowl);
    }

    public void addAdditional(Additionals additionals) {
        this.additions.add(additionals);
    }

    public double CalculateTotal() {
        double total = 0;
        // Could use stream here instead
        for (PokeBowl bowl : bowls) {

        }
        for (Additionals additionals : additions) {

        }
        return total;
    }

    public void confirm() {
        confirmed = true;
    }

}
