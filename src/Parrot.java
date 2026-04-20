public class Parrot implements Animal{
    private String name;
    private int age;

    public Parrot(String name, int age){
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
        return name + " is a parrot aged " + age + ". Colorful and talkative!";
    }
}
