package dut.pd3.practics.practic_2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

class TransactionAnalyzerTest {

    @Test
    void testCalculateTotalBalance() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("01-01-2023", 100.0, "Дохід"),
                new Transaction("02-01-2023", -50.0, "Витрата"),
                new Transaction("03-01-2023", 150.0, "Дохід")
        );

        double result = TransactionAnalyzer.calculateTotalBalance(transactions);
        Assertions.assertEquals(200.0, result, "Розрахунок загального балансу неправильний");
    }

    @Test
    void testCountTransactionsByMonth() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("01-02-2023", 50.0, "Дохід"),
                new Transaction("15-02-2023", -20.0, "Витрата"),
                new Transaction("05-03-2023", 100.0, "Дохід")
        );

        int countFeb = TransactionAnalyzer.countTransactionsByMonth(transactions, "02-2023");
        int countMar = TransactionAnalyzer.countTransactionsByMonth(transactions, "03-2023");

        Assertions.assertEquals(2, countFeb, "Кількість транзакцій за лютий неправильна");
        Assertions.assertEquals(1, countMar, "Кількість транзакцій за березень неправильна");
    }

    @Test
    void testFindTopExpenses() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("01-01-2024", 5000.0, "Зарплата"), // Дохід має ігноруватися
                new Transaction("02-01-2024", -100.0, "Витрата 1"),
                new Transaction("03-01-2024", -1200.0, "Витрата 2"),
                new Transaction("04-01-2024", -50.0, "Витрата 3"),
                new Transaction("05-01-2024", -300.0, "Витрата 4"),
                new Transaction("06-01-2024", -800.0, "Витрата 5"),
                new Transaction("07-01-2024", -200.0, "Витрата 6"),
                new Transaction("08-01-2024", -900.0, "Витрата 7"),
                new Transaction("09-01-2024", -400.0, "Витрата 8"),
                new Transaction("10-01-2024", -600.0, "Витрата 9"),
                new Transaction("11-01-2024", -700.0, "Витрата 10"),
                new Transaction("12-01-2024", -10.0, "Найменша витрата 11") // Не має потрапити в топ-10
        );

        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);

        Assertions.assertEquals(10, topExpenses.size(), "Повинно повернути рівно 10 витрат");
        Assertions.assertEquals(-1200.0, topExpenses.get(0).getAmount(), "Першою має бути найбільша витрата (-1200)");
        Assertions.assertEquals(-900.0, topExpenses.get(1).getAmount(), "Другою має бути витрата -900");
        Assertions.assertEquals(-50.0, topExpenses.get(9).getAmount(), "Останньою в топ-10 має бути -50");
    }
}