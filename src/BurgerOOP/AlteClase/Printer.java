package BurgerOOP.AlteClase;

public class Printer {
    private int tonerLevel;
    private int pagesPrinted;
    private boolean duplex;

    public Printer(int tonerLevel, boolean duplex){
        this.tonerLevel = (tonerLevel >= 0 && tonerLevel <=100) ? tonerLevel : -1;
        this.pagesPrinted = 0;
        this.duplex = duplex;
    }

    public int addToner(int tonerAmount){

        if(tonerLevel+tonerAmount<=0 || tonerLevel+tonerAmount > 100)
        {
            System.out.printf("Toner level out of reach %d\n",tonerLevel+tonerAmount);
            return -1;
        }
        tonerLevel += tonerAmount;
        System.out.printf("Toner level %d\n",tonerLevel);
        return tonerLevel;
    }
    public int printPages(int pages){
        int jobPages = (duplex) ? (pages/2) + (pages%2) : pages;
        pagesPrinted += jobPages;
        return jobPages;
    }
    public int getPages(){
        return pagesPrinted;
    }
}
