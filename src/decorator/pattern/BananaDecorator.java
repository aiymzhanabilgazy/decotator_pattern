package decorator.pattern;

public class BananaDecorator extends BentoDecorator {
    public BananaDecorator(IBentoCake BentoCake) {
        super(BentoCake);
    }
    public String addingBanana(){
        return "+ filling:banana.";
    }
    public int addingBananaPrice(){
        return 250;
    }
    @Override
    public String getDescription() {
        return super.getDescription() + addingBanana();
    }
    @Override
    public int getPrice() {
       return super.getPrice() + addingBananaPrice();
    }
}
