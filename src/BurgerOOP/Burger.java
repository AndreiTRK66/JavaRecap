package BurgerOOP;

import java.util.ArrayList;
import java.util.List;

public class Burger{
    private String burgerType;
    private double price;
    private List<Topping> toppings = new ArrayList<>();
    private int maxToppings = 3;

    public Burger(String burgerType, double price){
        this.burgerType = burgerType;
        this.price = price;


    }
    public double getBurgerPrice(){
       // int toppingNumber = maxToppings;
        double totalPrice = price;
        for (Topping topping : toppings) {

            totalPrice += topping.getToppingPrice();
        }
        return totalPrice;
    }


    public void addTopping(Topping topping){
        if(toppings.size() < maxToppings){
            toppings.add(topping);
        }else{
            System.out.println("You cant add more than 3 toppings");
        }


    }
    public void printBurger(){
        System.out.println("BurgerOOP.Burger type: " + burgerType + " of Price: " + price);
        //System.out.println("Toppings: " + topping1.printTopping() + topping2.printTopping() + topping3.printTopping());
        if(toppings.isEmpty()) {
            System.out.println("No toppings");
        }else{
            //System.out.println("Toppings: ");
            for(Topping t : toppings){
                System.out.print(t.printTopping());
            }
            System.out.println();
        }
    }
    protected void setMaxToppings(int max) {
        this.maxToppings = max;
    }
}
