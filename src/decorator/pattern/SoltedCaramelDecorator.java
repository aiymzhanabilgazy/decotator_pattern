package decorator.pattern;

public class SoltedCaramelDecorator extends BentoDecorator {
    public SoltedCaramelDecorator(IBentoCake bentoCake) {
        super(bentoCake);
    }
    public String addingSoltedCaramel() {
        return "+ filling: solted caramel.";
    }
    public int addingSoltedCaramelPrice() {
        return 300;
    }
    @Override
    public String getDescription() {
        return super.getDescription() + addingSoltedCaramel();
    }
    @Override
    public int getPrice() {
        return super.getPrice() + addingSoltedCaramelPrice();
    }
}
