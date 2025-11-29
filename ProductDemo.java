import java.util.Scanner;
public class ProductDemo {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the amount of products:");
        int productAmount=sc.nextInt();
   Product[] products=new Product[productAmount];


   String nameTemp;
   int stockTemp;
   String request;
   int requestedStock;

   for(int i=0;i<products.length;i++){
       System.out.println("Enter the name of the product:");
        nameTemp=sc.nextLine();  nameTemp=sc.nextLine();
       System.out.println("Enter the stock of product:");
       stockTemp=sc.nextInt();
       products[i]= new Product(nameTemp,stockTemp);
   }

   do {
       System.out.println("Enter the name of the product you want to buy.");
       request = sc.nextLine();
       request = sc.nextLine();
       System.out.println("Enter the amount of stock you want to buy.");
       requestedStock = sc.nextInt();
       boolean find=false;
       for (int i = 0; i < products.length; i++) {
           if (request.equals(products[i].getName())) {
               products[i].buyOne(request, requestedStock);
               find=true;
               break;
           }
       }
       if(!find) {
           System.out.println("No such product!");
       }
       for(int i=0;i<products.length;i++){
           products[i].printInfo();
       }
   }
   while(!request.equals("Q"));









    }
}
