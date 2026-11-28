
import transaction.Account;
import reports.TransactionReport;

class Main {
    public static void main(String[] args) {
    System.out.println("Lekhan K.M (1WN25CS123)\n");


        Account a = new Account(1001, 5000);

        a.deposit(2000);
        a.withdraw(1000);

        TransactionReport r = new TransactionReport();
        r.generateReport(a);
    }
}
