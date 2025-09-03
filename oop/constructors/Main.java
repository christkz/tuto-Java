public class Main {

    // create class attribute
    int Modelyear;
    String Modelname;

    // create with paramter for default year
    public Main(String Modelname) {

        this(2025, Modelname);
    }

    // create class constructor for the Main Class

    public Main(int year, String name) {

        Modelname = name;
        Modelyear = year;

    }

    public void info() {

        System.err.println(Modelyear + "  " + Modelname);
    }

    public static void main(String[] args) {

        Main cars1 = new Main(1996, "Nisan");
        Main cars2 = new Main("Toyota");
        Main cars3 = new Main(2022, "Honda");

        cars1.info();
        cars2.info();
        cars3.info();

    }
}