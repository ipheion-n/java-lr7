package simple;

import util.ConsoleUtil;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;
import java.util.function.Function;
import java.util.function.ToLongFunction;

/**
 * Лабораторна 7 (Simple Task), варіант 2 – через lambda-вирази та Stream API:
 * слово з мінімальною кількістю різних символів (перше з таких), вхід – рядок, вихід – масив String.
 */
public class LambdaMinDistinctWord {

    /** Кількість різних символів у слові. */
    static final ToLongFunction<String> DISTINCT = word -> word.chars().distinct().count();

    /** Знаходить слово з мінімальною кількістю різних символів. Stream.min при рівності повертає перший елемент. */
    static final Function<String, String[]> FIND = text -> text == null || text.isBlank()
            ? new String[0]
            : Arrays.stream(text.trim().split("\\s+"))
                    .min(Comparator.comparingLong(DISTINCT))
                    .map(w -> new String[] {w})
                    .orElse(new String[0]);

    public static String[] find(String text) {
        return FIND.apply(text);
    }

    public static void main(String[] args) {
        ConsoleUtil.setup();
        Scanner in = new Scanner(System.in, ConsoleUtil.charset());
        System.out.println("Лабораторна 7, варіант 2 (lambda): слово з мінімальною кількістю різних символів");
        while (true) {
            System.out.print("Введіть рядок зі словами (порожній рядок – вихід): ");
            if (!in.hasNextLine()) {
                break;
            }
            String line = in.nextLine();
            if (line.isBlank()) {
                break;
            }
            String[] result = find(line);
            System.out.println("Результат: " + Arrays.toString(result)
                    + " (різних символів: " + DISTINCT.applyAsLong(result[0]) + ")");
        }
        System.out.println("Роботу завершено.");
    }
}
