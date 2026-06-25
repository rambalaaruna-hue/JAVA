public class unaryOp {
    public static void main(String[] args) {
        
   int a=10;

   //unary plus and minus
   //int b= +a;
   //System.out.println(b);
   //int c= -a;
   //System.out.println(c);

   System.out.println(a++);//post-increment by 1 =10
   System.out.println(a);//11
   System.out.println(++a);//pre-increment by 1  =12
   
   int b=30;
   System.out.println(-b);//-30

   int c= 2;
   System.out.println(~c);//complement = -(2+1)=-3

   boolean d=true;
   System.out.println(!d);//false

}
}

//-,+,++,--,~,!
