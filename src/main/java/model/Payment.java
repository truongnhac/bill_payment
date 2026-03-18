package model;

public class Payment {
    private int id;
    private long amount;
    private String paymentDate;
    private String state; // PROCESSED | PENDING
    private int billId;

    public Payment(int id, long amount, String paymentDate, String state, int billId) {
        this.id = id;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.state = state;
        this.billId = billId;
    }

    public int getId() {
        return id;
    }

    public long getAmount() {
        return amount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public String getState() {
        return state;
    }

    public int getBillId() {
        return billId;
    }

    public void setState(String state) {
        this.state = state;
    }
}