package ConcreteComponents;

import Component.IBentoCake;

public class ClassicBentoCake implements IBentoCake {
    private String name;
    private int price;

    public ClassicBentoCake() {
        this.name = "Classic Bento Cake: vanilla layers and cream cheese";
        this.price = 3000;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    @Override
    public String getDescription() {
        return name;
    }

}
