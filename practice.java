class Animal {
    static void testClassMethod() {System.out.println("Animal");}
}
class Cat extends Animal {
    static void testClassMethod() {System.out.println("Cat");}
}

public class practice {
    public static void main(String args[]) {
        Cat myCat = new Cat();
        Animal myAnimal = myCat;
        Animal.testClassMethod();
        myAnimal.testClassMethod(); //bad to do, but you can see it uses the declared "Animal" class

        Cat.testClassMethod(); //Uses method in Cat
        myCat.testClassMethod(); //Uses method in Cat
        
        ((Animal) null).testClassMethod(); //Uses Animal method, doesn't look at instance
        ((Cat) null).testClassMethod(); //Uses Cat method, doesn't look at instance

    }
}
