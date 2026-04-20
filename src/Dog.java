public class Dog implements Animal{
    private String name;
    private int age;

    public Dog(String name, int age){
        this.name = name;
        this.age = age;
    }

    @Override
    public String getName(){
        return name;
    }

    @Override
    public int getAge(){
        return age;
    }

    @Override
    public String describe(){
        return "This dog's name is " + name + ", age is " + age + ". And it loves to bark.";
    }
}
