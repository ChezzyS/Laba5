package laba5;

import java.util.Arrays;

public class t6 {
        private int max;
        private int min;

        public t6() {
            this.max = 0;
            this.min = 0;
            System.out.println("Создан объект без аргументов. max = " + max + ", min = " + min);
        }

        public t6(int value) {
            setValues(value);
            System.out.println("Создан объект с одним аргументом (" + value + "). max = " + max + ", min = " + min);
        }

        public t6(int maxValue, int minValue) {
            this.max = Math.max(maxValue, minValue);
            this.min = Math.min(maxValue, minValue);
            System.out.println("Создан объект с двумя аргументами (" + maxValue + ", " + minValue + "). max = " + max + ", min = " + min);
        }

        public void setValues(int... values) {
            int currentMax = this.max;
            int currentMin = this.min;

            int[] allValues = new int[values.length + 2];
            System.arraycopy(values, 0, allValues, 0, values.length);
            allValues[values.length] = currentMax;
            allValues[values.length + 1] = currentMin;

            this.max = Arrays.stream(allValues).max().orElse(currentMax);
            this.min = Arrays.stream(allValues).min().orElse(currentMin);

            System.out.println("Метод setValues вызван с аргументами " + Arrays.toString(values) +
                    ". Обновлённые значения: max = " + max + ", min = " + min);
        }

        public void displayValues() {
            System.out.println("Текущие значения полей объекта: max = " + max + ", min = " + min);
        }


        public static void main(String[] args) {


            t6 obj1 = new t6(); // без аргументов
            obj1.displayValues();

            t6 obj2 = new t6(5); // с одним аргументом
            obj2.displayValues();

            t6 obj3 = new t6(10, 3); // с двумя аргументами
            obj3.displayValues();


            obj1.setValues(8); // один аргумент
            obj1.displayValues();

            obj2.setValues(2, 9, 1); // несколько аргументов
            obj2.displayValues();

            obj3.setValues(7, 4); // два аргумента
            obj3.displayValues();
        }
    }


