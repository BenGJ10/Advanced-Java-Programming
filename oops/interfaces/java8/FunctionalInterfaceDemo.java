package oops.interfaces.java8;

@FunctionalInterface 
public interface FunctionalInterfaceDemo {
    
    void getDetails(String name, int age);

    default String getDefaultDetails(String name, int age) {
        return "Name: " + name + ", Age: " + age;
    }

    static String getStaticDetails(String name, int age) {
        return "Name: " + name + ", Age: " + age;
    }
}
