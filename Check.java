import java.util.Scanner;
public class Check{
public static void main(String args[]){
  Scanner in = new Scanner(System.in);
  int div = in.nextInt();
  if(div%2==0){
    System.out.println("EVEN");
  }else{
     System.out.println("ODD");
       }
  }
}