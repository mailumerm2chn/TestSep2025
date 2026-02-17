package test;
import java.util.function.Supplier;

class Person {
    public Person() {
        System.out.println("Person created!");
    }
}

public class ConstructorReferenceExample {
    public static void main(String[] args) {
        // Constructor reference
        Supplier<Person> personSupplier = Person::new;

        // Create a new Person
        Person p = personSupplier.get();
    }
}
