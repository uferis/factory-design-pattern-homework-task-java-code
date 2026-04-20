public class AnimalFactory {
    public static Animal createAnimal (String name, int age, String type){
        if(type.equalsIgnoreCase("dog")) return new Dog(name, age);
        else if(type.equalsIgnoreCase("cat")) return new Cat(name, age);
        else if(type.equalsIgnoreCase("rabbit")) return new Rabbit(name, age);
        else if(type.equalsIgnoreCase("parrot")) return new Parrot(name, age);
        throw new IllegalArgumentException("Invalid animal type!!!");
    }

}
