import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class StreamTasks {
    private StreamTasks() {
    }

    public static double average(List<Integer> numbers) {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElseThrow(() -> new NoSuchElementException(
                        "Нельзя найти среднее пустого списка"));
    }

    public static List<String> uppercaseWithPrefix(List<String> strings) {
        return strings.stream()
                .map(text -> "new_" + text.toUpperCase(Locale.ROOT))
                .toList();
    }

    public static List<Long> squaresOfUnique(List<Integer> numbers) {
        Map<Integer, Long> counts = numbers.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(), Collectors.counting()));

        return numbers.stream()
                .filter(number -> counts.get(number) == 1)
                .map(number -> (long) number * number)
                .toList();
    }

    public static <T> T last(Collection<T> elements) {
        return elements.stream()
                .reduce((previous, current) -> current)
                .orElseThrow(() -> new NoSuchElementException("Коллекция пуста"));
    }

    public static long sumEven(int[] numbers) {
        return Arrays.stream(numbers)
                .filter(number -> number % 2 == 0)
                .asLongStream()
                .sum();
    }

    public static Map<Character, String> toMap(List<String> strings) {
        return strings.stream()
                .collect(Collectors.toMap(
                        StreamTasks::firstCharacter,
                        text -> text.substring(1),
                        (previous, current) -> current,
                        LinkedHashMap::new));
    }

    private static char firstCharacter(String text) {
        if (text.isEmpty()) {
            throw new IllegalArgumentException(
                    "У пустой строки нет первого символа");
        }
        return text.charAt(0);
    }
}
