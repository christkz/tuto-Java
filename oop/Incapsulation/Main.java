
public class Main{

    public static void main(String[] args) {

        Person myObject = new Person();
        Person myObject1 = new Person();
        Person myObject2 = new Person();
        Person myObject3 = new Person();
        
        myObject.setName("John");
        myObject1.setName("Eloi");
        myObject2.setName("Richard");
        myObject3.setName("Jean");

        System.err.println("Mon nom est : " + myObject.GetName());
        System.err.println("Mon nom est : " + myObject1.GetName());
        System.err.println("Mon nom est : " + myObject2.GetName());
        System.err.println("Mon nom est : " + myObject3.GetName());

    }
}