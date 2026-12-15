import java.awt.BorderLayout;
import java.util.Arrays;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

class StreamPanel extends LabPanel {
    private enum Operation {
        AVERAGE("Среднее", true),
        UPPERCASE("Верхний регистр и префикс", false),
        SQUARES("Квадраты уникальных чисел", true),
        LAST("Последний элемент", false),
        SUM("Сумма чётных", true),
        MAP("Строки в Map", false);

        private String label;
        private boolean numeric;

        Operation(String label, boolean numeric) {
            this.label = label;
            this.numeric = numeric;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private JComboBox<Operation> operation = new JComboBox<>(Operation.values());
    private JLabel hint = new JLabel();
    private JTextArea input = new JTextArea("1 2 6", 6, 42);

    StreamPanel() {
        JPanel inputs = new JPanel(new BorderLayout(0, 6));
        inputs.add(field("Метод", operation), BorderLayout.NORTH);
        inputs.add(new JScrollPane(input), BorderLayout.CENTER);
        inputs.add(hint, BorderLayout.SOUTH);
        operation.addActionListener(event -> updateHint());
        updateHint();
        setInputs(inputs);
    }

    private void updateHint() {
        Operation selected = operation.getItemAt(operation.getSelectedIndex());
        hint.setText(selected.numeric
                ? "Целые числа через пробел, запятую или перенос строки."
                : "Один элемент на строку. Для последнего элемента введите строки.");
    }

    private static int[] numbers(String text) {
        if (text.isBlank()) {
            return new int[0];
        }
        return Arrays.stream(text.strip().split("[,\\s]+"))
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    @Override
    void execute() {
        Operation selected = operation.getItemAt(operation.getSelectedIndex());
        String text = input.getText();
        Object result = switch (selected) {
            case AVERAGE -> StreamTasks.average(integerList(text));
            case UPPERCASE -> StreamTasks.uppercaseWithPrefix(text.lines().toList());
            case SQUARES -> StreamTasks.squaresOfUnique(integerList(text));
            case LAST -> StreamTasks.last(text.lines().toList());
            case SUM -> StreamTasks.sumEven(numbers(text));
            case MAP -> StreamTasks.toMap(text.lines().toList());
        };
        write(result.toString());
    }

    private static List<Integer> integerList(String text) {
        return Arrays.stream(numbers(text)).boxed().toList();
    }
}
