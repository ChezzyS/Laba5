package laba5;

public class t3 {

        // Два целочисленных поля
        private int firstNumber;
        private int secondNumber;

        // Конструктор без аргументов (по умолчанию)
        public t3() {
            this.firstNumber = 0;
            this.secondNumber = 0;
            System.out.println("Создан объект NumberPair без аргументов. Значения полей: " + firstNumber + ", " + secondNumber);
        }

        // Конструктор с одним аргументом
        public t3(int firstNumber) {
            this.firstNumber = firstNumber;
            this.secondNumber = 0;
            System.out.println("Создан объект NumberPair с одним аргументом. Значения полей: " + firstNumber + ", " + secondNumber);
        }

        // Конструктор с двумя аргументами
        public t3(int firstNumber, int secondNumber) {
            this.firstNumber = firstNumber;
            this.secondNumber = secondNumber;
            System.out.println("Создан объект NumberPair с двумя аргументами. Значения полей: " + firstNumber + ", " + secondNumber);
        }

        // Метод для вывода значений полей в консоль
        public void displayValues() {
            System.out.println("Текущие значения полей: firstNumber = " + firstNumber + ", secondNumber = " + secondNumber);
        }
    }

    // Класс для демонстрации работы
     class mainT3 {
        public static void main(String[] args) {
            // Создаем объекты с использованием разных конструкторов

            // 1. Объект без передачи аргументов
            t3 pair1 = new t3();
            pair1.displayValues();

            // 2. Объект с передачей одного аргумента
            t3 pair2 = new t3(42);
            pair2.displayValues();

            // 3. Объект с передачей двух аргументов
            t3 pair3 = new t3(10, 25);
            pair3.displayValues();
        }
    }

