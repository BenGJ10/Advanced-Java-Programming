package superclass.entity;

public class Person {
    
    private String name;
    private String activity;

    public Person(){
        this.name = "Default Name";
        this.activity = "Default Activity";
    }

    public Person(String name, String activity) {
        this.name = name;
        this.activity = activity;
    }

    public void doActivity() {
        System.out.println(this.name + " is doing " + this.activity);
    }
}
