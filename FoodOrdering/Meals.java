package FoodOrdering;

public abstract class Meals extends BaseFunctionalities implements MealsInterface{



        public void placeOrder(int qty){
            int res = qty * 100;
            this.setTotalPrice(res);
            System.out.println("Order placed successfully");
            System.out.println("Total Price:");
            System.out.println(this.getTotalPrice());

        }
    public void placeOrder(int qty ,int discount){
        int disc = (qty * 100)*discount/100;
        this.setTotalPrice((qty*100)-disc);
        System.out.println("Order placed suceccssfully ");
        System.out.println("Your Discount:");
        System.out.println(discount);
        System.out.println("Total Price:");
        System.out.println(this.getTotalPrice()
        );
        }


        public void cancel(){
            System.out.println("Order cancelled");
        }
}
