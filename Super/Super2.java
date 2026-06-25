package Super;
//Invoking parent class Constructor using super keyword

class Device{
    Device()
    {
       
        System.out.println("Iam an electronic device.");
        
    }
}
class Tv extends Device{
    Tv()
    {
        super();
        System.out.println("Iam a Tv.");
    }
}
public class Super2 {
    public static void main(String[] args) {
        Tv t=new Tv();
    }
    
}
