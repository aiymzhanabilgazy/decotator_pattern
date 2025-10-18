package ConcreteDecorators;

import Component.IBentoCake;
import Decorator.BentoDecorator;

public class BananaDecorator extends BentoDecorator {
    private String topping;
    private int toppingPrice;


    public BananaDecorator(IBentoCake bentoCake){
        super(bentoCake);
        this.topping = "banana topping";
        this.toppingPrice = 250;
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
       return super.getPrice() + toppingPrice;
    }
}
