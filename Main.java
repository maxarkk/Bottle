public class Main {
    public static void main(String[] args) {
        double amt;
        Bottle water = new Bottle(1000.0);
        amt = water.updateAmount(400.0);
        System.out.println(amt);
        amt = water.updateAmount(100.0);
        System.out.println(amt);
        amt = water.updateAmount(300.0);
        System.out.println(amt);

        Bottle shampoo = new Bottle(40.0);
        amt = shampoo.updateAmount(30.0);
        System.out.println(amt);
        amt = shampoo.updateAmount(1.0);
        System.out.println(amt);
    }
}
