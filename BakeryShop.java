import java.util.Scanner;
public class BakeryShop {
 String [] arr  = {"Coffee", "latte" , "matcha", "Bun" , "croissant" };
 int [] prices = {500 , 650 , 700 , 200 , 350 };
    
 public void displayMenu() {
        for (int i=0;i<arr.length;i++)
            System.out.println(arr[i] + " " + prices[i]);
        }
    

   void takeOrder(){ 
     Scanner c = new Scanner(System.in);
     String again;
     int totalBill = 0;
     do {
     System.out.println("place order");
     String x = c.nextLine();
     System.out.println("enter quantity");

     int z = c.nextInt();
     c.nextLine();

     if (z <= 0) {
    System.out.println("Invalid quantity");
  } 
    else{
      boolean found=false;
      for (int i=0;i<arr.length;i++)
       {if (x.equals(arr[i]))
       {
         found=true;
            System.out.println("available "+x);
            System.out.println(" your order is", ""+ x +" ","quantity" ," "+ z + " total: " + (z * prices[i]));
            totalBill += z * prices[i];
         break;}  
        }

         if (!found){
             System.out.println("not available "+ x );     
         }
        }
          System.out.println("Would you like to place another order (yes/no):");
         again = c.nextLine();
        }
        while (again.equals("yes")); 
        System.out.println("Your final bill is: " + totalBill);
    }
    public static void main(String[] args) {  
      System.out.println("well come to BakeryShop");
      System.out.println("what would u like to order today ?");
       BakeryShop b = new BakeryShop();
       b.displayMenu();
       b.takeOrder();
    }
}
     
