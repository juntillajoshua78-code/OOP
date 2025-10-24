package Dogs;

// DogMain.java
public class DogMain {
    public static void main(String[] args) {
        Dog dog1 = new Dog("Bialen", "Golden Retriever");
        Dog dog2 = new Dog("Tadena", "Beagle");

        dog1.setName("Sunday");
        dog2.setBreed("Beagle");

        dog1.displayInfo();
        dog2.displayInfo();
    }
}
