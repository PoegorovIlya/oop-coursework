import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

class TranslationPanel extends LabPanel {
    private JTextField dictionaryPath = new JTextField("dictionary.txt");
    private JTextArea text = new JTextArea("dog look to the window, dog look forward", 6, 42);

    TranslationPanel() {
        JButton dictionaryButton = new JButton("Выбрать словарь…");
        dictionaryButton.addActionListener(event -> chooseDictionary());
        JPanel dictionary = field("Словарь", dictionaryPath);
        dictionary.add(dictionaryButton, BorderLayout.EAST);

        JButton textButton = new JButton("Загрузить текст из файла…");
        textButton.addActionListener(event -> loadText());
        JPanel fileInputs = new JPanel(new GridLayout(0, 1, 0, 6));
        fileInputs.add(dictionary);
        fileInputs.add(textButton);

        text.setLineWrap(true);
        text.setWrapStyleWord(true);
        JPanel inputs = new JPanel(new BorderLayout(0, 6));
        inputs.add(fileInputs, BorderLayout.NORTH);
        inputs.add(new JScrollPane(text), BorderLayout.CENTER);
        setInputs(inputs);
    }

    private Path chooseFile(String title) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle(title);
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile().toPath();
        }
        return null;
    }

    private void chooseDictionary() {
        Path path = chooseFile("Выберите словарь UTF-8");
        if (path != null) {
            dictionaryPath.setText(path.toString());
        }
    }

    private void loadText() {
        Path path = chooseFile("Выберите текст для перевода");
        if (path != null) {
            try {
                text.setText(Files.readString(path, StandardCharsets.UTF_8));
            } catch (IOException | SecurityException exception) {
                write("\n");
                showError(new FileReadException("Не удалось прочитать " + path
                        + ": " + exception.getMessage(), exception));
            }
        }
    }

    @Override
    void execute() throws FileReadException, InvalidFileFormatException {
        String filename = dictionaryPath.getText().strip();
        if (filename.isEmpty()) {
            throw new IllegalArgumentException("Укажите путь к словарю.");
        }
        Translator translator = Translator.load(Path.of(filename));
        write(translator.translate(text.getText()));
    }
}
