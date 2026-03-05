package BurgerOOP;

public class Drink{
    private String type;
    private String size;
    private double price;

    public Drink(String type, String size){
        this.type = type;
        this.size = size;
        ChangeDrinkSize(size);
    }
    public double getDrinkPrice(){
        return price;
    }

    public void ChangeDrinkSize(String size){
        this.size = size;
        this.price = size.equals("B") ? 10 : size.equals("M") ? 7 : 5;
    }
    public void printDrink(){
        System.out.println("BurgerOOP.Drink type: "+type+" of size: "+size + " with the price: "+price);
    }
}
