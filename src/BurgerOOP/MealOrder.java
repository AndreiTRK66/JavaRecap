package BurgerOOP;

public class MealOrder {
    private Burger burger;
    private Drink drink;
    private SideItem sideItem;

    public MealOrder(){
        burger = new Burger("Regular",10);
        drink = new Drink("Coke", "S");
        sideItem = new SideItem("fries", 5);
    }
    public MealOrder(Burger burger, Drink drink, SideItem sideItem){
        this.burger = burger;
        this.drink = drink;
        this.sideItem = sideItem;
    }



    public void addTopping(Topping topping){
        burger.addTopping(topping);
    }
    public void ChangeDrinkSize(String size){
        drink.ChangeDrinkSize(size);
    }

    public void printOrder(){
        burger.printBurger();
        drink.printDrink();
        sideItem.printSideItem();
        double totalPrice = burger.getBurgerPrice() + drink.getDrinkPrice() + sideItem.getSideItemPrice();
        System.out.println("Total price of your order is " + totalPrice);
        System.out.println("--------------------------------------------");
    }
}
