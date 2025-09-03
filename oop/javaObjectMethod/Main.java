
public class Main {
    // int x = 5;
    // int y;
    

    static void myStaticmethod() {

        System.err.println("This is my static methode void");
    }

    public void MyPublicMethod() {

        System.out.println("This is my public method void");
    }

    public void MyNissanSpeed(int maxSpeed) {

        System.err.println("My  nissan versa speed  is : " + maxSpeed);

    }

    public void MyNisanMode(String Mymodel) {

        System.err.println("Model of my nisan is " + Mymodel);
    }

    public static void main(String[] args) {

        Main objctMain = new Main();
        // objctMain.y = 50;
        // objctMain.x = 150;

        // System.err.println("LE nombre est " + objctMain.x);
        // System.err.println("Le 2eme m=nombre est " + objctMain.y);

        myStaticmethod();// static method can be access without passing on the object
        objctMain.MyPublicMethod();// public method can been access only when you passed on the object

        Main objctCar = new Main();

        objctCar.MyNisanMode("Versa");
        objctCar.MyNissanSpeed(580);

    }

}
