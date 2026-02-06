package domain.entities;

import domain.exceptions.DomainException;

public class Account {

    private Integer number;
    private String holder;
    private Double balance = 0.00;
    private Double withdrawLimit;

    public Account(){}

    public Account(Integer number, String holder, Double balance, Double withdrawLimit) {
        this.number = number;
        this.holder = holder;
        this.withdrawLimit = withdrawLimit;

        //Utilização do metodo "deposit" para possíveis implementações de regras de negócio para depósito.
        deposit(balance);
    }

    public void deposit(Double amount) {
        this.balance += amount;
    }

    public void withdraw(Double amount) throws DomainException {
        if(amount > getBalance()){
            throw new DomainException("Not enough balance.");
        }

        if(amount > withdrawLimit){
            throw new DomainException("The amount exceeds withdraw limit.");
        }

        balance -= amount;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public Double getWithdrawLimit() {
        return withdrawLimit;
    }

    public void setWithdrawLimit(Double withdrawLimit) {
        this.withdrawLimit = withdrawLimit;
    }

    public Double getBalance() {
        return balance;
    }
}
