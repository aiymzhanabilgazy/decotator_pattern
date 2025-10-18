package ConcreteComponents;

import Component.IBentoCake;

public class ChocolateBentoCake implements IBentoCake {
    private String name;
    private int price;

    public ChocolateBentoCake() {
        this.name = "Chocolate Bento Cake: chocolate layers and cream cheese";
        this.price = 3100;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getPrice(){
        return price;
    }
    public void setPrice(int price){
        this.price = price;
    }


    @Override
    public String getDescription() {
        return name;
    }
}
