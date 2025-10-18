import ConcreteComponents.ChocolateBentoCake;
import ConcreteComponents.ClassicBentoCake;
import Component.IBentoCake;
import ConcreteDecorators.BananaDecorator;
import ConcreteDecorators.SoltedCaramelDecorator;

public class Main {
    public static void main(String[] args) {
        IBentoCake classicBentoCake = new ClassicBentoCake();
        System.out.println(classicBentoCake.getDescription()+"\n"+classicBentoCake.getPrice()+"tenge");

        IBentoCake chocolateBentoCake = new ChocolateBentoCake();
        System.out.println(chocolateBentoCake.getDescription()+"\n"+chocolateBentoCake.getPrice()+"tenge");

        IBentoCake classicCakeWithBanana = new BananaDecorator(classicBentoCake);
        System.out.println(classicCakeWithBanana.getDescription() + "\n" + classicCakeWithBanana.getPrice()+ "tenge");

        IBentoCake chocolateCakeWithBananaAndCaramel = new SoltedCaramelDecorator(new BananaDecorator(chocolateBentoCake));
        System.out.println(chocolateCakeWithBananaAndCaramel.getDescription() +"\n" + chocolateCakeWithBananaAndCaramel.getPrice() + "tenge");



    }
}
