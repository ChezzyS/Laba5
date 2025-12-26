package timuws;

import java.util.Scanner;
import java.util.regex.Pattern;

public class t_1410 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            String inputPhrase = scanner.nextLine();
            scanner.close();

            // Разбиваем фразу на слова, используя все небуквенные символы как разделители
            String[] words = Pattern.compile("[^a-zA-Z]").split(inputPhrase);

            // Фильтруем пустые строки (могут появиться из-за разделителей в начале/конце)
            java.util.List<String> wordList = java.util.Arrays.stream(words)
                    .filter(word -> !word.isEmpty())
                    .map(String::toLowerCase) // Приводим к нижнему регистру для сравнения
                    .toList();

            int totalTime = 0;

            // Считаем общее время: сумма длин всех слов (по правилу вл’хургов — время = длина слова)
            for (String word : wordList) {
                totalTime += word.length();
            }

            System.out.println(totalTime);
        }
    }


