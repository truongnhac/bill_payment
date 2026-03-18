package service;

public class WalletService {
    private long balance = 0;

    public void cashIn(long amount) {
        balance += amount;
    }

    public long getBalance() {
        return balance;
    }
}