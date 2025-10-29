package ru.abovousqueadmala;

public class LegacyDiscountCalculator {

    // Возвращает итоговую сумму (но сейчас реализация неверная)
    public double calc(java.util.List<LegacyItem> items) {
        double sum = 0.0;
        for (LegacyItem it : items) {
            // нет проверок, возможны NPE и отрицательные цены/кол-ва
            double line = it.price * it.qty;
            sum += line;
        }
        // Пытается применить обе скидки сразу (неверно)
        if (sum > 10000) {
            sum = sum * 0.9;
        }
        // скидка на FOOD применена поверх общей (тоже неверно)
        for (LegacyItem it : items) {
            if ("FOOD".equals(it.category)) {
                sum -= (it.price * it.qty) * 0.05;
            }
        }
        return sum; // double, без округления, накопление ошибки
    }

    public static class LegacyItem {
        public String name;
        public double price;
        public int qty;
        public String category;
        public LegacyItem(String name, double price, int qty, String category) {
            this.name = name; this.price = price; this.qty = qty; this.category = category;
        }
    }
}
