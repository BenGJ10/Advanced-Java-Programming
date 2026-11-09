package superclass;

import superclass.entity.Person;

public class ObjectClassDemo {
    public static void main(String[] args) {
        Person person = new Person();
        Class personClass = person.getClass();

        System.out.println("Class Name: " + personClass.getName());
        System.out.println("Superclass Name: " + personClass.getSuperclass().getName());

        Person person1 = new Person("Ben", "Coding");
        Person person2 = new Person("Ben", "Coding");

        System.out.println("Hash Code of person1: " + person1.hashCode());
        System.out.println("Hash Code of person2: " + person2.hashCode());

        System.out.println("person1 equals person2: " + person1.equals(person2));
    }
}
