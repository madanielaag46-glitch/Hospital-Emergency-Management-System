
package model;

public abstract class Person {

    // Private attributes
    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Setter for age
    public void setAge(int age) {
        this.age = age;
    }

    // Abstract method
    public abstract String getPersonType();

    // Display person information
    public void displayInformation() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Person Type: " + getPersonType());
    }
}
