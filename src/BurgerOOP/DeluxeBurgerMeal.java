package BurgerOOP;

public class DeluxeBurgerMeal extends MealOrder {
    public DeluxeBurgerMeal(){
        super(new DeluxeBurger(),new Drink("Coke","B"),new SideItem("Big Fries",10));

    }
}
