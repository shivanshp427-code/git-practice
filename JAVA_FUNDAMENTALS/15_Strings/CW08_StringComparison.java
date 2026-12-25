package TOPIC_13;

public class CW08_StringComparison {
    public static void main(String[] args) {
       String s1 = "Patel";
       String s2 = "Patel";
       String s3 = new String("Patel");

       if(s1.equals(s2)) {
           System.out.println("String are equal");
       }
       else {
           System.out.println("String ae not equal");
       }
       if(s1.equals(s3)) {
           System.out.println("Strings are equal");
       }
       else {
           System.out.println("Strings are not equal");
       }
    }
}
