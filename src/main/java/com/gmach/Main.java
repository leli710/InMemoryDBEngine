package com.gmach;

import com.gmach.builder.TableBuilder;
import com.gmach.conditions.*;
import com.gmach.model.*;
import com.gmach.observer.LogObserver;
import com.gmach.operations.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== InMemoryDBEngine Demo ===");
        System.out.println();

        Database database = new Database("LoanDB");
        database.addObserver(new LogObserver());
        System.out.println("Logging system initialized");
        System.out.println();

        Table borrowersTable = new TableBuilder("borrowers")
                .addColumn("id", DataType.STRING, true, true)
                .addColumn("full_name", DataType.STRING, false, true)
                .addColumn("phone", DataType.STRING, false, false)
                .addColumn("address", DataType.STRING, false, false)
                .build();

        Table loansTable = new TableBuilder("loans")
                .addColumn("loan_id", DataType.INT, true, true)
                .addColumn("borrower_id", DataType.STRING, true, false)
                .addColumn("borrower_name", DataType.STRING, true, false)
                .addColumn("amount", DataType.INT, true, false)
                .addColumn("due_date", DataType.DATE, true, false)
                .addColumn("paid", DataType.BOOL, true, false)
                .build();

        Table paymentsTable = new TableBuilder("payments")
                .addColumn("borrower_id", DataType.STRING, true, false)
                .addColumn("loan_id", DataType.INT, true, false)
                .addColumn("payment_number", DataType.INT, true, false)
                .addColumn("total_payments", DataType.INT, true, false)
                .addColumn("payment_amount", DataType.INT, true, false)
                .build();

        database.addTable(borrowersTable);
        database.addTable(loansTable);
        database.addTable(paymentsTable);

        System.out.println("\n=== Inserting sample data ===");

        addBorrower(database, borrowersTable, "123456789", "John Smith", "050-1234567", "New York");
        addBorrower(database, borrowersTable, "987654321", "Jane Doe", "052-9876543", "Los Angeles");
        addBorrower(database, borrowersTable, "111222333", "Bob Johnson", "053-1112223", "Chicago");

        addLoan(database, loansTable, 1, "123456789", "John Smith", 50000, LocalDate.of(2024, 1, 15), false);
        addLoan(database, loansTable, 2, "987654321", "Jane Doe", 30000, LocalDate.of(2023, 12, 1), false);
        addLoan(database, loansTable, 3, "111222333", "Bob Johnson", 80000, LocalDate.of(2024, 2, 1), true);
        addLoan(database, loansTable, 4, "123456789", "John Smith", 20000, LocalDate.of(2024, 1, 20), true);
        addLoan(database, loansTable, 5, "987654321", "Jane Doe", 100000, LocalDate.of(2023, 11, 15), false);

        addPayment(database, paymentsTable, "123456789", 1, 3, 12, 5000);
        addPayment(database, paymentsTable, "987654321", 2, 8, 10, 3000);
        addPayment(database, paymentsTable, "987654321", 5, 2, 20, 5000);

        System.out.println("\n=== Condition examples ===");

        System.out.println("\nOverdue unpaid loans:");
        LocalDate today = LocalDate.now();
        System.out.println("   (checking against today: " + today + ")");

        Condition expiredCondition = new AndCondition(
                new LessThanCondition("due_date", today),
                new EqualsCondition("paid", false)
        );
        printResults(new QueryOperation(expiredCondition).execute(loansTable, database));

        System.out.println("\nDeleting paid loans:");
        new DeleteOperation(new EqualsCondition("paid", true)).execute(loansTable, database);

        System.out.println("\nQuery payments by borrower ID:");
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter borrower ID: ");
            String userId = scanner.nextLine();
            getPaymentsByBorrowerId(database, paymentsTable, userId);
        }

        System.out.println("\nLargest loan:");
        Row biggestLoan = findBiggestLoan(new QueryOperation(new AlwaysTrueCondition()).execute(loansTable, database));
        if (biggestLoan != null) {
            System.out.println("   Borrower: " + biggestLoan.getValue("borrower_name") +
                    ", Amount: $" + biggestLoan.getValue("amount"));
        }

        System.out.println("\nMarking loans as paid:");
        String updateUserId = "123456789";
        System.out.println("   Updating loans for borrower ID: " + updateUserId);
        List<Row> updatedRows = new UpdateOperation(
                new EqualsCondition("borrower_id", updateUserId), "paid", true
        ).execute(loansTable, database);

        if (updatedRows.isEmpty()) {
            System.out.println("   No loans found for borrower ID: " + updateUserId);
        } else {
            System.out.println("   Updated " + updatedRows.size() + " loans to paid");
        }

        System.out.println("\n=== Prototype Pattern Demo ===");
        Table clonedTable = loansTable.clone();
        System.out.println("Table cloned successfully: " + clonedTable.getName());
        System.out.println("   Original rows: " + loansTable.getRows().size());
        System.out.println("   Cloned rows:   " + clonedTable.getRows().size());
    }

    private static void addBorrower(Database db, Table table, String id, String name, String phone, String address) {
        Row row = new Row();
        row.setValue("id", id);
        row.setValue("full_name", name);
        row.setValue("phone", phone);
        row.setValue("address", address);
        new InsertOperation(row).execute(table, db);
    }

    private static void addLoan(Database db, Table table, int loanId, String borrowerId, String borrowerName,
                                int amount, LocalDate dueDate, boolean paid) {
        Row row = new Row();
        row.setValue("loan_id", loanId);
        row.setValue("borrower_id", borrowerId);
        row.setValue("borrower_name", borrowerName);
        row.setValue("amount", amount);
        row.setValue("due_date", dueDate);
        row.setValue("paid", paid);
        new InsertOperation(row).execute(table, db);
    }

    private static void addPayment(Database db, Table table, String borrowerId, int loanId,
                                   int currentPayment, int totalPayments, int amount) {
        Row row = new Row();
        row.setValue("borrower_id", borrowerId);
        row.setValue("loan_id", loanId);
        row.setValue("payment_number", currentPayment);
        row.setValue("total_payments", totalPayments);
        row.setValue("payment_amount", amount);
        new InsertOperation(row).execute(table, db);
    }

    private static void printResults(List<Row> results) {
        if (results.isEmpty()) {
            System.out.println("   No results found");
        } else {
            System.out.println("   Found " + results.size() + " result(s):");
            for (Row row : results) {
                System.out.println("   - Loan " + row.getValue("loan_id") +
                        ": " + row.getValue("borrower_name") +
                        ", Amount: $" + row.getValue("amount"));
            }
        }
    }

    private static Row findBiggestLoan(List<Row> loans) {
        if (loans.isEmpty()) return null;
        Row biggest = loans.get(0);
        int maxAmount = (int) biggest.getValue("amount");
        for (Row loan : loans) {
            int amount = (int) loan.getValue("amount");
            if (amount > maxAmount) {
                maxAmount = amount;
                biggest = loan;
            }
        }
        return biggest;
    }

    private static void getPaymentsByBorrowerId(Database db, Table table, String borrowerId) {
        System.out.println("   Searching for borrower ID: " + borrowerId);
        List<Row> payments = new QueryOperation(new EqualsCondition("borrower_id", borrowerId)).execute(table, db);

        if (payments.isEmpty()) {
            System.out.println("   No payments found for borrower ID: " + borrowerId);
        } else {
            System.out.println("   Found " + payments.size() + " payment(s):");
            for (Row payment : payments) {
                int current = (int) payment.getValue("payment_number");
                int total = (int) payment.getValue("total_payments");
                System.out.println("   Loan " + payment.getValue("loan_id") +
                        ": payment " + current + "/" + total + ", remaining: " + (total - current));
            }
        }
    }
}





