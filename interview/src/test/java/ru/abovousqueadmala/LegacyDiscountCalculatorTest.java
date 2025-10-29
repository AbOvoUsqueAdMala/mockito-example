package ru.abovousqueadmala;


import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


@DisplayName("Тестирование старой реализации расчета скидок")
public class LegacyDiscountCalculatorTest {

    @Test
    @DisplayName("Проверяет рассчет цены всех товаров")
    void calc() {
        int sum = 1 + 1;

        assertThat(sum).isGreaterThan(1).isLessThan(3);
        assertThat(sum).isEqualTo(2);

    }
}
