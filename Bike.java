public class Bike {
    static int wheels=2;
    String color="";
public static void main(String[] args)
{
    Bike RoyalEnfield = new Bike();
    Bike R15 = new Bike();
    Bike Duke = new Bike();
    System.out.println("Number of wheels:"+RoyalEnfield.wheels);
    System.out.println("Number of wheels:"+R15.wheels);
    System.out.println("Number of wheels:"+Duke.wheels);
    RoyalEnfield.color="black";
    R15.color="blue";
    Duke.color="orange";
    System.out.println(""+RoyalEnfield.color);
    System.out.println(""+R15.color);
    System.out.println(""+Duke.color);


}
}
