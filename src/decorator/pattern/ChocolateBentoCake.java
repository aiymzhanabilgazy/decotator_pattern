package decorator.pattern;

public class ChocolateBentoCake implements IBentoCake {
    @Override
    public String getDescription() {
        return "Chocolate Bento Cake:chocolate layers and cream cheese. ";
    }
    @Override
    public int getPrice() {
        return 3100;
    }
}
