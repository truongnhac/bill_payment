package model;

public class Bill {
    private int id;
    private String type;
    private long amount;
    private String dueDate;
    private String state;
    private String provider;

    public Bill(int id, String type, long amount, String dueDate, String state, String provider) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.dueDate = dueDate;
        this.state = state;
        this.provider = provider;
    }

    public int getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public long getAmount() {
        return amount;
    }

    public String getDueDate() {
        return dueDate;
    }

    public String getState() {
        return state;
    }

    public String getProvider() {
        return provider;
    }

    public void setState(String state) {
        this.state = state;
    }
}