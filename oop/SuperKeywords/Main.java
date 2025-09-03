package SuperKeywords;

class Annimal {
    public void animalSound(){
        System.out.println("The animal makes a sound"); 
    }   
}

class Dog extends Annimal {
    public void animalSound() {

        super.animalSound();           //call the method from the parent class
        System.out.println("The dog says: bow wow");
    }   
}   

public class Main {
    public static void main(String[] args) {
        Dog myDog = new Dog();  // Create a Dog object
        myDog.animalSound();
    }   
    
}
