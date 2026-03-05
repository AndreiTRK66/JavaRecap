package BurgerOOP.AlteClase;

public class Account {
    private int balance;
    private String name;
    private String address;

    public Account(){
        this(567,"Andrei","Iasi");
    }
    public Account(int balance, String name, String address){
        this.balance = balance;
        this.name = name;
        this.address = address;
    }

    public void withdraw(int amount){
        if(balance - amount >= 0){
            balance -= amount;
            System.out.println("You withdrew " + amount + " and now you have" + balance);
        } else {
            System.out.println("You don't have enough money, you only have" + balance);
        }

    }

    public void deposit(int amount){
        balance += amount;
        System.out.println("After you deposited" + amount + " your total is " + balance);
    }

    public void setBalance(int balance){
        this.balance = balance;
    }
    public int getBalance(){
        return balance;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setAddress(String address){
        this.address = address;
    }
    public String getAddress(){
        return address;
    }

}
