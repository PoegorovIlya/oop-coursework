import java.awt.BorderLayout;
import java.awt.CardLayout;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::openWindow);
    }

    private static void openWindow() {
        JFrame window = new JFrame("Курсовая работа по ООП");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] names = {"01 — Перемещение героя", "02 — Аннотации и Reflection",
                "03 — Переводчик", "04 — Stream API"};
        JComboBox<String> selector = new JComboBox<>(names);
        CardLayout layout = new CardLayout();
        JPanel cards = new JPanel(layout);
        cards.add(new MovementPanel(), names[0]);
        cards.add(new ReflectionPanel(), names[1]);
        cards.add(new TranslationPanel(), names[2]);
        cards.add(new StreamPanel(), names[3]);
        selector.addActionListener(event ->
                layout.show(cards, names[selector.getSelectedIndex()]));

        JPanel navigation = new JPanel();
        navigation.add(new JLabel("Лабораторная работа"));
        navigation.add(selector);
        window.add(navigation, BorderLayout.NORTH);
        window.add(cards, BorderLayout.CENTER);
        window.setSize(800, 620);
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }
}
