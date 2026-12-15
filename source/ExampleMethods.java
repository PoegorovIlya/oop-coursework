import java.util.function.Consumer;

class ExampleMethods {
    record Item(String name) {}

    private Consumer<String> output;

    ExampleMethods(Consumer<String> output) {
        this.output = output;
    }

    @Repeat(5)
    public void printPublic(String text) {
        output.accept("printPublic: " + text);
    }

    public void showPublic(int number) {
        output.accept("showPublic: " + number);
    }

    @Repeat(2)
    protected void printPair(int number, String text) {
        output.accept("printPair: " + number + ", " + text);
    }

    protected void showProtected(boolean flag) {
        output.accept("showProtected: " + flag);
    }

    @Repeat(3)
    private void printItem(Item item, boolean flag, double weight) {
        output.accept("printItem: " + item.name() + ", " + flag + ", " + weight);
    }

    @Repeat(1)
    private void printNumber(long number) {
        output.accept("printNumber: " + number);
    }
}
