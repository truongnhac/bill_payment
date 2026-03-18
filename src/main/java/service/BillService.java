package service;

import model.Bill;

import java.util.ArrayList;
import java.util.List;

public class BillService {

    private List<Bill> bills = new ArrayList<>();

    public BillService() {
        bills.add(new Bill(1, "ELECTRIC", 200000, "25/10/2020", "NOT_PAID", "EVN HCMC"));
        bills.add(new Bill(2, "WATER", 175000, "30/10/2020", "NOT_PAID", "SAVACO HCMC"));
        bills.add(new Bill(3, "INTERNET", 800000, "30/11/2020", "NOT_PAID", "VNPT"));
    }

    public List<Bill> getAllBills() {
        return bills;
    }

    public Bill getBillById(int id) {
        for (Bill bill : bills) {
            if (bill.getId() == id) {
                return bill;
            }
        }
        return null;
    }
}