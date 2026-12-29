class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

public class AnimalDemo extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }

    public static void main(String[] args) {
        AnimalDemo d = new AnimalDemo();
        d.eat();
        d.bark();
    }
}
