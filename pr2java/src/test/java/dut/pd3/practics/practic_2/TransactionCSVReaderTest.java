package dut.pd3.practics.practic_2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.StringReader;
import java.util.List;

class TransactionCSVReaderTest {

    @Test
    void testParseTransactions() throws IOException {
        String csvData = """
                Дата, Сума, Категорія
                05-12-2023, -450, Сільпо
                10-12-2023, 8000, Зарплата
                """;

        List<Transaction> transactions = TransactionCSVReader.parseTransactions(new StringReader(csvData));

        Assertions.assertEquals(2, transactions.size(), "Має бути зчитано 2 транзакції (без заголовка)");
        Assertions.assertEquals("05-12-2023", transactions.get(0).getDate());
        Assertions.assertEquals(-450.0, transactions.get(0).getAmount());
        Assertions.assertEquals("Сільпо", transactions.get(0).getDescription());
        Assertions.assertEquals(8000.0, transactions.get(1).getAmount());
    }
}