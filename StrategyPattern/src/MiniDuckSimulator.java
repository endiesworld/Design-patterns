public class MiniDuckSimulator {

    public static void main(String[] args) {
        Duck miniduck = new MallardDuck();
        miniduck.performFly();
        miniduck.performQuack();
        miniduck.swim();

        System.out.println("******************");

        Duck model = new ModelDuck();
        model.performFly();
        model.setFlyBehavior(new FlyRocketPowered()); // Change behavior at runtime
        model.performFly();
    }
}
