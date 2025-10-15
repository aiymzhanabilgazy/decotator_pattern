package decorator.pattern;

public class Main {
    public static void main(String[] args) {
        IBentoCake classicBentoCake = new ClassicBentoCake();
        System.out.println(classicBentoCake.getDescription() + classicBentoCake.getPrice());

        IBentoCake chocolateBentoCake = new ChocolateBentoCake();
        System.out.println(chocolateBentoCake.getDescription() + chocolateBentoCake.getPrice());


        IBentoCake classicBentoCakeWithBanana = new BananaDecorator(new ClassicBentoCake());
        System.out.println(classicBentoCakeWithBanana.getDescription() + classicBentoCakeWithBanana.getPrice());

        IBentoCake classicBentoCakeWithSoltedCaramel = new SoltedCaramelDecorator(new ClassicBentoCake());
        System.out.println(classicBentoCakeWithSoltedCaramel.getDescription() + classicBentoCakeWithSoltedCaramel.getPrice());

        IBentoCake chocolateBentoCakeWithBananaAndSoltedCaramel = new SoltedCaramelDecorator(new BananaDecorator(new ChocolateBentoCake()));
        System.out.println(chocolateBentoCakeWithBananaAndSoltedCaramel.getDescription() + chocolateBentoCakeWithBananaAndSoltedCaramel.getPrice());




    }
}
