package decorator.pattern;

public class BentoDecorator implements IBentoCake{
    private IBentoCake bentoCake;

    public BentoDecorator(IBentoCake bentoCake) {
        this.bentoCake = bentoCake;
    }
    @Override
    public String getDescription() {
        return bentoCake.getDescription();
    }
    @Override
    public int getPrice() {
        return bentoCake.getPrice();
    }
}
