package dut.pd3.practics.practic_2;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        String filePath = "https://informer.com.ua/dut/java/pr2.csv";

        // 1. Читання даних
        List<Transaction> transactions = TransactionCSVReader.readTransactionsFromUrl(filePath);

        // 2. Загальний баланс
        double totalBalance = TransactionAnalyzer.calculateTotalBalance(transactions);
        TransactionReportGenerator.printBalanceReport(totalBalance);

        // 3. Кількість транзакцій за місяць
        String monthYear = "01-2024";
        int transactionsCount = TransactionAnalyzer.countTransactionsByMonth(transactions, monthYear);
        TransactionReportGenerator.printTransactionsCountByMonth(monthYear, transactionsCount);

        // 4. 10 найбільших витрат
        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);
        TransactionReportGenerator.printTopExpensesReport(topExpenses);

        // 5. Самостійна робота: найбільша та найменша витрата за період
        LocalDate startDate = LocalDate.of(2023, 12, 1);
        LocalDate endDate = LocalDate.of(2023, 12, 31);
        Optional<Transaction> maxExpense = TransactionAnalyzer.findMaxExpenseInPeriod(transactions, startDate, endDate);
        Optional<Transaction> minExpense = TransactionAnalyzer.findMinExpenseInPeriod(transactions, startDate, endDate);
        TransactionReportGenerator.printMinMaxExpensesInPeriod(startDate, endDate, maxExpense, minExpense);

        // 6. Самостійна робота: візуалізація витрат по категоріях та місяцях
        Map<String, Double> expensesByCategory = TransactionAnalyzer.calculateExpensesByCategory(transactions);
        TransactionReportGenerator.printVisualExpensesReport("Сумарні витрати по категоріях", expensesByCategory);

        Map<String, Double> expensesByMonth = TransactionAnalyzer.calculateExpensesByMonth(transactions);
        TransactionReportGenerator.printVisualExpensesReport("Сумарні витрати по місяцях", expensesByMonth);
    }
}