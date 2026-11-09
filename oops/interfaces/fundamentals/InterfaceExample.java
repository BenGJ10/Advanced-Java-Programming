package oops.interfaces.fundamentals;

public interface InterfaceExample {

    public static final String locality = "Mavelikkara";

    public abstract String getDetails();

    // Automatically public and abstract
    int getPhoneNumber();

    public default String getInfo() {
        return "This is a default method in the interface.";
    }

    public static String getLocality() {
        return locality;
    }
}
