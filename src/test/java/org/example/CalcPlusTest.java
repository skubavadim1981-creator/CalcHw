package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalcPlusTest {
    @ParameterizedTest(name = "#{index} - сложение {0} и {1}, ожидаем {2}")
    @CsvSource({"1, 2, 3", "-1, 2, 1", "0, 0, 0"})
    @DisplayName("Проверка суммирования")
    void summa(int a, int b, int expectedResult) {
        CalcPlus calculator = new CalcPlus();
        int result = calculator.summa(a, b);
        Assertions.assertEquals(expectedResult, result, "Не тот ответ");
    }

    @ParameterizedTest(name = "#{index} - вычитание {0} и {1}, ожидаем {2}")
    @CsvSource({"1, 2, -1", "-1, 2, -3", "0, 0, 0"})
    @DisplayName("Проверка вычитания")
    void minus(int a, int b, int expectedResult) {
        CalcPlus calculator = new CalcPlus();
        int result = calculator.minus(a, b);
        Assertions.assertEquals(expectedResult, result, "Не тот ответ");
    }
}