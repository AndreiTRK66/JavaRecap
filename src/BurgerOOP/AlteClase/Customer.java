package BurgerOOP.AlteClase;

public class Customer {
    private String name;
    private int creditLimit;
    private String email;

    public Customer(String name, int creditLimit, String email){
        this.name = name;
        this.creditLimit = creditLimit;
        this.email = email;

        System.out.println("Prima metoda " + name + " " + creditLimit + " " + email + " \n");
    }
    public Customer(){
        this("Andrei",2000,"yahoo");
        System.out.println("A doua metoda " + name + " " + creditLimit + " " + email + " \n");
    }
    public Customer(String name, String email){
        this(name,3000,email);
        System.out.println("A treia metoda " + name + " " + creditLimit + " " + email + " \n");
    }

    public String getName(){
        return name;
    }
    public int getCreditLimit(){
        return creditLimit;
    }
    public String getEmail(){
        return email;
    }

}
