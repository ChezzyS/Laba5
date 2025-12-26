package laba5;

public class t2 {

        private char startSymbol;
        private char endSymbol;

        public void setStartSymbol(char symbol) {
            this.startSymbol = symbol;
        }

        public void setEndSymbol(char symbol) {
            this.endSymbol = symbol;
        }

        public void printSymbolsInRange() {
            char min = (startSymbol <= endSymbol) ? startSymbol : endSymbol;
            char max = (startSymbol <= endSymbol) ? endSymbol : startSymbol;

            for (char c = min; c <= max; c++) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }

    // Класс для демонстрации работы
    class mainT2 {
        public static void main(String[] args) {
            t2 range = new t2();

            // Пример 1: A → D
            range.setStartSymbol('A');
            range.setEndSymbol('D');
            System.out.print("Диапазон A–D: ");
            range.printSymbolsInRange();

            // Пример 2: D → A (обратный порядок)
            range.setStartSymbol('D');
            range.setEndSymbol('A');
            System.out.print("Диапазон D–A: ");
            range.printSymbolsInRange();

            // Пример 3: цифры 1 → 5
            range.setStartSymbol('1');
            range.setEndSymbol('5');
            System.out.print("Диапазон 1–5: ");
            range.printSymbolsInRange();

            // Пример 4: символы ! → &
            range.setStartSymbol('!');
            range.setEndSymbol('&');
            System.out.print("Диапазон !–&: ");
            range.printSymbolsInRange();
        }
    }


