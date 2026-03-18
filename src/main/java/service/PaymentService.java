package service;

import model.Payment;
import java.util.ArrayList;
import java.util.List;

public class PaymentService {
    private List<Payment> payments = new ArrayList<>();
    private int counter = 1;

    public void addPayment(long amount, String date, String state, int billId) {
        payments.add(new Payment(counter++, amount, date, state, billId));
    }

    public List<Payment> getAllPayments() {
        return payments;
    }
}