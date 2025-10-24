package Person;
// PersonMain.java
public class PersonMain {
    public static void main(String[] args) {
        Person person1 = new Person("Bialen", 30);
        Person person2 = new Person("Sunday", 25);

        person1.displayInfo();
        person2.displayInfo();
    }
}
