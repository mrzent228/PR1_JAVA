package dut.pd3.practics.practic_2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public abstract class TransactionCSVReader {

    // Метод для завантаження даних за посиланням (URL)
    public static List<Transaction> readTransactionsFromUrl(String filePath) {
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(URI.create(filePath).toURL().openStream(), StandardCharsets.UTF_8))) {
            return parseTransactions(br);
        } catch (IOException e) {
            System.err.println("Помилка при читанні файлу: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // Універсальний метод парсингу (Задача 1.2* — відокремлюємо обробку від джерела)
    public static List<Transaction> parseTransactions(Reader reader) throws IOException {
        List<Transaction> transactions = new ArrayList<>();
        try (BufferedReader br = (reader instanceof BufferedReader) ? (BufferedReader) reader : new BufferedReader(reader)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] values = line.split(",");
                // Пропускаємо рядок заголовка (наприклад, "Дата, Сума, Категорія"), якщо другий стовпець не число
                if (values.length < 3 || !isNumeric(values[1].trim())) {
                    continue;
                }

                String date = values[0].trim();
                double amount = Double.parseDouble(values[1].trim());
                String description = values[2].trim();

                transactions.add(new Transaction(date, amount, description));
            }
        }
        return transactions;
    }

    private static boolean isNumeric(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}