package BurgerOOP;

public class SideItem {
    private String type;
    private double price;

    public SideItem(String type, double price){
        this.type = type;
        this.price = price;
    }
    public double getSideItemPrice(){
        return price;
    }
    public void printSideItem(){
        System.out.println("Side Item type: "+type+" of Price: "+price);
    }
}
