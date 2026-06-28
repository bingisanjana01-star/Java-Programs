class Animal{
    String name;
    int age;
    Animal(String name,int age) {
        this.name=name;
        this.age=age;
    }
    void sound(){
        System.out.println("Ohhhhoooooo!");
    }
}
class Dog extends Animal{
    String breed;
    Dog(String name,int age,String breed){
        super(name,age);
        this.breed=breed;
    }
    void sound(){
        System.out.println("Bow Bowww");
    }
}
public class Inheritance {
    public static void main(String[] args){
        Animal a = new Animal("Sweety",10);
        Dog d = new Dog("ROcky",12,"kukka");
        System.out.println(a.age);
        System.out.println(d.breed);
        a.sound();
        d.sound();
    }
}