package BurgerOOP;

public class Topping {
    private String type;
    private double price;

    public Topping(String type, double price){
        this.type = type;
        this.price = price;
    }
    public double getToppingPrice(){
        return price;
    }
    public String printTopping(){
        if(type != null){
            return "BurgerOOP.Topping: " + type + " of price: " +price + " | ";
        }
        return "";
    }
    public void setToppingPrice(double price){
        this.price = price;
    }
}
