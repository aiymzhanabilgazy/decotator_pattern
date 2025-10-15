package decorator.pattern;

public class ClassicBentoCake implements IBentoCake{
    @Override
    public String getDescription() {
        return "Classic bento cake: vanilla layers and cream cheese. ";
    }
    @Override
    public int getPrice(){
        return 3000;
    }
}
