package dut.pd3.practics.practic_2;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class TransactionReportGenerator {

    private static final double STAR_VALUE = 1000.0; // 1 символ '*' = 1000 грн

    public static void printBalanceReport(double totalBalance) {
        System.out.printf("Загальний баланс: %.2f грн%n", totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("\n10 найбільших витрат:");
        for (Transaction expense : topExpenses) {
            System.out.printf("  %-25s : %.2f грн%n", expense.getDescription(), expense.getAmount());
        }
    }

    public static void printMinMaxExpensesInPeriod(LocalDate start, LocalDate end,
                                                   Optional<Transaction> maxExpense,
                                                   Optional<Transaction> minExpense) {
        System.out.printf("\nАналіз витрат за період з %s по %s:%n", start, end);
        maxExpense.ifPresentOrElse(
                t -> System.out.printf("  Найбільша витрата: %s (%.2f грн) [%s]%n", t.getDescription(), t.getAmount(), t.getDate()),
                () -> System.out.println("  Найбільша витрата: даних не знайдено")
        );
        minExpense.ifPresentOrElse(
                t -> System.out.printf("  Найменша витрата:  %s (%.2f грн) [%s]%n", t.getDescription(), t.getAmount(), t.getDate()),
                () -> System.out.println("  Найменша витрата: даних не знайдено")
        );
    }

    public static void printVisualExpensesReport(String title, Map<String, Double> expensesMap) {
        System.out.println("\n" + title + " (1 '*' = " + (int) STAR_VALUE + " грн):");
        expensesMap.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(entry -> {
                    int starsCount = (int) Math.round(entry.getValue() / STAR_VALUE);
                    String stars = "*".repeat(Math.max(1, starsCount));
                    System.out.printf("  %-25s | %10.2f грн | %s%n", entry.getKey(), entry.getValue(), stars);
                });
    }
}