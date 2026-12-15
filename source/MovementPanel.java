import javax.swing.JComboBox;
import javax.swing.JTextField;

class MovementPanel extends LabPanel {
    private Hero hero = new Hero();
    private JComboBox<String> movement = new JComboBox<>(
            new String[] {"Пешком", "На лошади", "Полететь"});
    private JTextField from = new JTextField("Деревня");
    private JTextField to = new JTextField("Замок");

    MovementPanel() {
        setInputs(fields(field("Способ", movement),
                field("Откуда", from), field("Куда", to)));
    }

    @Override
    void execute() {
        String start = from.getText().strip();
        String destination = to.getText().strip();
        if (start.isEmpty() || destination.isEmpty()) {
            throw new IllegalArgumentException("Укажите обе точки маршрута.");
        }
        hero.setMovement(switch (movement.getSelectedIndex()) {
            case 0 -> new Walking();
            case 1 -> new Riding();
            case 2 -> new Flying();
            default -> throw new IllegalStateException("Выберите способ перемещения.");
        });
        write(hero.move(start, destination));
    }
}
