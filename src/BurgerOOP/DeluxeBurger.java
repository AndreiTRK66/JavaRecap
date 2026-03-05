package BurgerOOP;

public class DeluxeBurger extends Burger {

    public DeluxeBurger() {
        super("Deluxe BurgerOOP.Burger", 20);
        setMaxToppings(5);
    }
    public double getBurgerPrice(){
        return 20;
    }

}
