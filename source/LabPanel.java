import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GridLayout;
import java.lang.reflect.InvocationTargetException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;

abstract class LabPanel extends JPanel {
    private JTextArea output = new JTextArea(9, 50);

    private JPanel inputArea = new JPanel(new BorderLayout(6, 6));

    LabPanel() {
        super(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        inputArea.setBorder(BorderFactory.createTitledBorder("Входные данные"));
        JButton run = new JButton("Выполнить");
        run.addActionListener(event -> runLab());
        inputArea.add(run, BorderLayout.SOUTH);

        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        JScrollPane outputScroll = new JScrollPane(output);
        outputScroll.setBorder(BorderFactory.createTitledBorder("Результат"));
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, inputArea, outputScroll);
        split.setResizeWeight(0.55);
        add(split, BorderLayout.CENTER);
    }

    void setInputs(JPanel inputs) {
        inputArea.add(inputs, BorderLayout.CENTER);
    }

    static JPanel field(String label, Component input) {
        JPanel row = new JPanel(new BorderLayout(8, 0));
        row.add(new JLabel(label), BorderLayout.WEST);
        row.add(input, BorderLayout.CENTER);
        return row;
    }

    static JPanel fields(Component... rows) {
        JPanel fields = new JPanel(new GridLayout(0, 1, 0, 6));
        for (Component row : rows) {
            fields.add(row);
        }
        JPanel form = new JPanel(new BorderLayout());
        form.add(fields, BorderLayout.NORTH);
        return form;
    }

    void write(String text) {
        output.append(text);
    }

    void showError(Throwable error) {
        if (error instanceof InvocationTargetException invocation) {
            error = invocation.getCause();
        }
        String message = error.getMessage();
        write("Ошибка: " + (message == null ? error.getClass().getSimpleName() : message));
    }

    private void runLab() {
        output.setText("");
        try {
            execute();
        } catch (Exception exception) {
            showError(exception);
        }
        output.setCaretPosition(0);
    }

    abstract void execute() throws Exception;
}
