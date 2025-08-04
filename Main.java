public class Main {
    public static void main(String[] args) {
        Animal myDog = new Dog();  // Polymorphism
        Animal myCat = new Cat();  // Polymorphism

        myDog.sound();  // Output: "Woof!"
        myCat.sound();  // Output: "Meow!"
    }
}