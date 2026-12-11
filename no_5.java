package workshop_2;
class Animal1 {
    Animal1() {
        System.out.println("Animal created");
    }
}

class Dog1 extends Animal1 {
    Dog1() {
        super();
        System.out.println("Dog created");
    }
}

public class no_5 {
    public static void main(String[] args) {
        Dog1 dog = new Dog1();
    }
}