class Animal{
    String name;
    int age;
    void sound(){
        System.out.println("Ohhhhoooooo!");
    }
}
class Dog extends Animal{
    String breed;
    void sound(){
        System.out.println("Bow Bowww");
    }
}
public class Inheritance {
    public static void main(String[] args){
        Animal a = new Animal();
        Dog d = new Dog();
        System.out.println(a.age);
        System.out.println(d.breed);
        a.sound();
        d.sound();
}