package laba5;

public class t5 {

        // Закрытое целочисленное поле
        private int value;

        // Конструктор без аргументов (поле получает 0)
        public t5() {
            this.value = 0;
            System.out.println("Создан объект без аргументов. Поле = " + value);
        }

        // Конструктор с целочисленным аргументом
        public t5(int initValue) {
            setValue(initValue); // Используем метод setValue для соблюдения логики задания
            System.out.println("Создан объект с аргументом " + initValue + ". Поле = " + value);
        }

        // Открытый метод для присваивания значения полю
        public void setValue(int newValue) {
            if (newValue > 100) {
                this.value = 100;
                System.out.println("Значение (" + newValue + ") превышает 100. Поле установлено в 100.");
            } else {
                this.value = newValue;
                System.out.println("Поле установлено в " + newValue);
            }
        }

        // Перегрузка метода setValue — без аргументов (поле получает 0)
        public void setValue() {
            this.value = 0;
            System.out.println("Метод вызван без аргументов. Поле установлено в 0.");
        }

        // Метод для проверки значения поля
        public int getValue() {
            System.out.println("Текущее значение поля: " + value);
            return value;
        }

        // Основной метод для демонстрации работы класса
        public static void main(String[] args) {
            // 1. Создаём объект без аргументов (поле = 0)
            t5 obj1 = new t5();
            obj1.getValue();

            // 2. Создаём объект с аргументом (поле инициализируется через конструктор)
            t5 obj2 = new t5(50);
            obj2.getValue();

            // 3. Присваиваем значение через метод с аргументом (в пределах 100)
            obj2.setValue(75);
            obj2.getValue();

            // 4. Присваиваем значение через метод с аргументом (превышает 100)
            obj2.setValue(150);
            obj2.getValue();

            // 5. Присваиваем значение через метод без аргументов (поле = 0)
            obj2.setValue();
            obj2.getValue();
        }
    }

