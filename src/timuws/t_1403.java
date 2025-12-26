package timuws;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class t_1403 {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            int n = scanner.nextInt();
            List<Order> orders = new ArrayList<>();

            // Читаем входные данные
            for (int i = 0; i < n; i++) {
                int deadline = scanner.nextInt();
                int reward = scanner.nextInt();
                orders.add(new Order(i + 1, deadline, reward)); // i+1 — номер заказа
            }

            // Сортируем по сроку доставки, затем по вознаграждению (убыв.)
            orders.sort(Comparator.comparing(Order::getDeadline)
                    .thenComparing(Order::getReward, Comparator.reverseOrder()));

            List<Integer> deliveryOrder = new ArrayList<>(); // Порядок доставки
            int currentDay = 1; // Текущий день (начинаем с 1)

            for (Order order : orders) {
                if (currentDay <= order.getDeadline()) { // Можно доставить вовремя
                    deliveryOrder.add(order.getNumber());
                    currentDay++; // Переходим к следующему дню
                }
            }

            // Выводим результат
            System.out.println(deliveryOrder.size());
            for (int i = 0; i < deliveryOrder.size(); i++) {
                System.out.print(deliveryOrder.get(i));
                if (i < deliveryOrder.size() - 1) System.out.print(" ");
            }
        }
    }

    class Order {
        private int number;
        private int deadline;
        private int reward;

        public Order(int number, int deadline, int reward) {
            this.number = number;
            this.deadline = deadline;
            this.reward = reward;
        }

        public int getNumber() { return number; }
        public int getDeadline() { return deadline; }
        public int getReward() { return reward; }
    }



