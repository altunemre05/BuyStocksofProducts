public class Product {
    private String name;
    private int stock;

   public Product(String name,int stock){
        this.name=name;
        this.stock=stock;
    }
    public String getName(){
        return name;
    }
    public void getStock(){
        System.out.println(stock);
    }
    public void setName(String newName){
        this.name=newName;
    }
    public void setStock(int newStock){
        this.stock=newStock;
    }


   public void buyOne(String stockName, int buyStock){

            if (stock >= buyStock) {
                stock -= buyStock;
            } else {
                System.out.println("Out of stock.");
            }
        }


   public void printInfo(){
        System.out.println("Name: "+name+" Stock: "+stock);
   }

}
