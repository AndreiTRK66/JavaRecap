package BurgerOOP.AlteClase;

public class Employee extends Worker {

    private long employeeId;
    private String hireDate;

    private static int idNumber = 1;

    public Employee(){

    }

    public Employee(String name,String birthDate,String hireDate){
        super(name,birthDate);
        this.hireDate = hireDate;
        this.employeeId = idNumber++;
    }

    @Override
    public String toString() {
        return "BurgerOOP.AlteClase.Employee{" +
                "employeeId=" + employeeId +
                ", hireDate='" + hireDate + '\'' +
                "} " + super.toString();
    }
}
