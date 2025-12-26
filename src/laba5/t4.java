package laba5;

public class t4 {
        // Символьное поле
        private char symbol;
        // Целочисленное поле
        private int number;

        // Конструктор с двумя аргументами (целое число и символ)
        public t4(int num, char ch) {
            this.number = num;
            this.symbol = ch;
            System.out.println("Конструктор с двумя аргументами: число = " + number + ", символ = " + symbol);
        }

        // Конструктор с одним аргументом типа double
        public t4(double d) {
            // Действительная часть (целая) определяет код символа
            int intPart = (int) d;
            this.symbol = (char) intPart;

            // Дробная часть (десятые и сотые) определяет значение целочисленного поля
            double fractionalPart = d - intPart;
            this.number = (int) (fractionalPart * 100); // Умножаем на 100, чтобы получить десятые и сотые

            System.out.println("Конструктор с double: число = " + number + ", символ = " + symbol + " (код " + intPart + ")");
        }

        // Метод для вывода значений полей в консоль
        public void displayFields() {
            System.out.println("Текущие значения: символ = " + symbol + ", число = " + number);
        }

        // Основной метод для демонстрации работы класса
        public static void main(String[] args) {
            // Создаем объект с использованием конструктора с двумя аргументами
            t4 obj1 = new t4(65, 'A');
            obj1.displayFields();

            // Создаем объект с использованием конструктора с одним аргументом типа double
            t4 obj2 = new t4(65.1267);
            obj2.displayFields();
        }
    }

