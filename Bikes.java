public class Bikes {
    static void braking()
    {
        System.out.println("Bike halts when brakes applied.");
    }
    void mileage(int s)
    {
        System.out.println("Mileage is " +s+ "kmph");
    }
    public static void main(String[] args) {
        Bikes RoyalEnfield = new Bikes();
        Bikes R15 = new Bikes();
        Bikes Duke = new Bikes();
        RoyalEnfield.braking();
        R15.braking();
        Duke.braking();
        RoyalEnfield.mileage(40);
        R15.mileage(35);
        Duke.mileage(45);



    }
}
