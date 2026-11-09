package oops.polymorphism;

public class Main {
    public static void main(String args[]){
        Person person = new Person("Alice", "reading");
        person.doActivity();

        Ben ben = new Ben();
        ben.doActivity();
    }
}
