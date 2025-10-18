package ConcreteDecorators;

import Component.IBentoCake;
import Decorator.BentoDecorator;

public class SoltedCaramelDecorator extends BentoDecorator {
    private String topping;
    private int toppingPrice;

    public SoltedCaramelDecorator(IBentoCake bentoCake) {
        super(bentoCake);
        this.topping = "solted caramel";
        this.toppingPrice = 300;
    }
    public String getTopping() {
        return topping;
    }
    public void setTopping(String topping) {
        this.topping = topping;
    }
    public int getToppingPrice() {
        return toppingPrice;
    }
    public void setToppingPrice(int toppingPrice) {
        this.toppingPrice = toppingPrice;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + "+" + topping;
    }
    @Override
    public int getPrice() {
        return super.getPrice()  + toppingPrice;
    }
}
