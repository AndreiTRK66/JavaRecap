package BurgerOOP;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MealOrder regular = new MealOrder();
        regular.printOrder();

        Burger burger = new Burger("Big Mac", 20);
        Drink cola = new Drink("Cola", "B");
        SideItem bigFries = new SideItem("Big Fries",10);
        MealOrder big = new MealOrder(burger,cola,bigFries);
        Topping t1 = new Topping("Bacon", 3);
        Topping t2 = new Topping("Ham", 4);
        Topping t3 = new Topping("Cheese", 2);
        Topping t4 = new Topping("Extra Bun", 1);
        Topping t5 = new Topping("Extra meat", 5);
        big.addTopping(t1);
        big.addTopping(t2);
        big.addTopping(t3);
        big.addTopping(t4);
        big.ChangeDrinkSize("M");
        big.printOrder();

        //BurgerOOP.Burger deluxe = new BurgerOOP.DeluxeBurger();

        DeluxeBurgerMeal deluxeMeal = new DeluxeBurgerMeal();
        deluxeMeal.addTopping(t4);
        deluxeMeal.addTopping(t3);
        deluxeMeal.printOrder();

    }
}