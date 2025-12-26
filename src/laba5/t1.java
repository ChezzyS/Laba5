package laba5;

public class t1 {

        // Закрытое символьное поле
        private char symbol;

        // Метод для присвоения значения полю
        public void setSymbol(char symbol) {
            this.symbol = symbol;
        }

        // Метод, возвращающий код символа
        public int getSymbolCode() {
            return (int) this.symbol;
        }

        // Метод для вывода символа и его кода в консоль
        public void displaySymbolInfo() {
            System.out.println("Символ: " + this.symbol);
            System.out.println("Код символа: " + this.getSymbolCode());
        }
    }

    // Класс с методом main для демонстрации работы
    class mainT1 {
        public static void main(String[] args) {
            // Создаем экземпляр класса
            t1 handler = new t1();

            // Устанавливаем значение символа
            handler.setSymbol('X');

            // Выводим информацию о символе в консоль
            handler.displaySymbolInfo();

            // Дополнительно демонстрируем получение кода символа через метод
            System.out.println("Полученный код: " + handler.getSymbolCode());
        }
    }

