package command;

import service.BillService;

import java.util.ArrayList;
import java.util.List;

import model.Bill;
import service.WalletService;
import service.PaymentService;
import model.Payment;

public class CommandProcessor {

    private WalletService walletService = new WalletService();
    private BillService billService = new BillService();
    private PaymentService paymentService = new PaymentService();

    public void process(String[] args) {
        if (args.length == 0) {
            System.out.println("No command provided");
            return;
        }

        String command = args[0].trim().toUpperCase();

        switch (command) {
            case "CASH_IN":
                handleCashIn(args);
                break;
            case "LIST_BILL":
                handleListBill();
                break;
            case "PAY":
                handlePay(args);
                break;
            case "DUE_DATE":
                handleDueDate();
                break;
            case "SCHEDULE":
                handleSchedule(args);
                break;

            case "LIST_PAYMENT":
                handleListPayment();
                break;
            case "SEARCH_BILL_BY_PROVIDER": // 👈 thêm dòng này
                handleSearchByProvider(args);
                break;
            default:
                System.out.println("Unknown command");
        }
    }

    private void handleSearchByProvider(String[] args) {
        if (args.length < 2) {
            System.out.println("Missing provider");
            return;
        }

        String provider = args[1].toLowerCase();

        System.out.println("Bill No. | Type | Amount | Due Date | State | Provider");

        for (Bill bill : billService.getAllBills()) {
            if (bill.getProvider().toLowerCase().contains(provider)) {
                System.out.println(
                        bill.getId() + " | " +
                                bill.getType() + " | " +
                                bill.getAmount() + " | " +
                                bill.getDueDate() + " | " +
                                bill.getState() + " | " +
                                bill.getProvider());
            }
        }
    }

    private void handleSchedule(String[] args) {
        if (args.length < 3) {
            System.out.println("Missing input");
            return;
        }

        int billId = Integer.parseInt(args[1]);
        String date = args[2];

        Bill bill = billService.getBillById(billId);

        if (bill == null) {
            System.out.println("Bill not found");
            return;
        }

        paymentService.addPayment(bill.getAmount(), date, "PENDING", billId);

        System.out.println("Payment for bill id " + billId + " is scheduled on " + date);
    }

    private void handleListPayment() {
        List<Payment> list = paymentService.getAllPayments();

        if (list.isEmpty()) {
            System.out.println("No payment history");
            return;
        }

        System.out.println("No. Amount Date State BillId");

        for (Payment p : list) {
            System.out.println(
                    p.getId() + " | " +
                            p.getAmount() + " | " +
                            p.getPaymentDate() + " | " +
                            p.getState() + " | " +
                            p.getBillId());
        }
    }

    private void handleDueDate() {
        boolean found = false;

        System.out.println("Bill No. | Type | Amount | Due Date | Provider");

        for (Bill bill : billService.getAllBills()) {
            if (bill.getState().trim().equalsIgnoreCase("NOT_PAID")) {
                found = true;

                System.out.println(
                        bill.getId() + " | " +
                                bill.getType() + " | " +
                                bill.getAmount() + " | " +
                                bill.getDueDate() + " | " +
                                bill.getProvider());
            }
        }

        if (!found) {
            System.out.println("No unpaid bills found.");
        }
    }

    private void handleCashIn(String[] args) {
        if (args.length < 2) {
            System.out.println("Missing amount");
            return;
        }

        long amount = Long.parseLong(args[1]);
        walletService.cashIn(amount);

        System.out.println("Your available balance: " + walletService.getBalance());
    }

    private void handleListBill() {
        System.out.println("Bill No. | Type | Amount | Due Date | State | Provider");

        for (Bill bill : billService.getAllBills()) {
            System.out.println(
                    bill.getId() + " | " +
                            bill.getType() + " | " +
                            bill.getAmount() + " | " +
                            bill.getDueDate() + " | " +
                            bill.getState() + " | " +
                            bill.getProvider());
        }
    }

    private void handlePay(String[] args) {
        if (args.length < 2) {
            System.out.println("Missing bill id");
            return;
        }

        List<Bill> selectedBills = new ArrayList<>();

        for (int i = 1; i < args.length; i++) {
            int id = Integer.parseInt(args[i]);
            Bill bill = billService.getBillById(id);

            if (bill == null) {
                System.out.println("Sorry! Not found a bill with such id");
                return;
            }

            if (!bill.getState().trim().equalsIgnoreCase("NOT_PAID")) {
                continue;
            }

            selectedBills.add(bill);
        }

        if (selectedBills.isEmpty()) {
            System.out.println("All bills already paid");
            return;
        }

        long total = 0;
        for (Bill b : selectedBills) {
            total += b.getAmount();
        }

        if (walletService.getBalance() < total) {
            System.out.println("Sorry! Not enough fund to proceed with payment.");
            return;
        }

        for (Bill b : selectedBills) {
            walletService.cashIn(-b.getAmount());
            b.setState("PAID");

            paymentService.addPayment(
                    b.getAmount(),
                    b.getDueDate(),
                    "PROCESSED",
                    b.getId());

            System.out.println("Payment has been completed for Bill with id " + b.getId() + ".");
        }

        System.out.println("Your current balance is: " + walletService.getBalance());
    }
}