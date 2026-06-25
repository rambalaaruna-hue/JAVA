public class StringExample {
    public static void main(String[] args) {
        String s="Skylab is";
        String s1=new String("RRR");
        String s2=new String("rrr");
        String s3=new String(" Aruna");
        System.out.println(s.charAt(2));
        System.out.println(s.lastIndexOf('a'));
        System.out.println(s.contains("ky"));
        System.out.println(s.length());
        System.out.println(s.endsWith("s"));
        System.out.println(s.replace('b','a'));
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());
        System.out.println(s.concat("RRR"));
        System.out.println(s.substring(3));//lab is
        System.out.println(s.equals(s1));
        System.out.println(s1.equalsIgnoreCase(s2));
        System.out.println(s2.isEmpty());
        System.out.println(s3.trim());//Removes space 
    }
}
