import java.util.Map;
import javax.swing.JCheckBox;
import javax.swing.JTextField;

class ReflectionPanel extends LabPanel {
    private JTextField integer = new JTextField("42");
    private JTextField text = new JTextField("пример");
    private JTextField item = new JTextField("образец");
    private JCheckBox flag = new JCheckBox("Да", true);
    private JTextField weight = new JTextField("2.5");
    private JTextField longNumber = new JTextField("100");

    ReflectionPanel() {
        setInputs(fields(field("Целое число (int)", integer),
                field("Строка (String)", text), field("Имя предмета (Item)", item),
                field("Флаг (boolean)", flag), field("Вес (double)", weight),
                field("Длинное целое (long)", longNumber)));
    }

    @Override
    void execute() throws Exception {
        Map<Class<?>, Object> values = Map.of(
                int.class, Integer.parseInt(integer.getText().strip()),
                String.class, text.getText(),
                ExampleMethods.Item.class, new ExampleMethods.Item(item.getText()),
                boolean.class, flag.isSelected(),
                double.class, Double.parseDouble(weight.getText().strip()),
                long.class, Long.parseLong(longNumber.getText().strip()));
        ExampleMethods target = new ExampleMethods(line -> write(line + "\n"));
        RepeatRunner.run(target, values);
    }
}
