/// 2/12/2026
/// Kai D. Gonzalez
/// Exercise 05 Java for Android Dev.

public class Main {
    public static void main(String[] args) {
        // Essential tests important for functionality testing
        BasicTests.testAddingPersonAndLookup();

        // Basic input for the actual exercise
        Person person1 = new Person("Johnson", "steven@gmail.com");
        Person person2 = new Person("Smith", "apple.com");
        Person person3 = new Person("Doe", "doe.com");

        AddressBook book = new AddressBook();
        book.addNewPerson(person1);
        book.addNewPerson(person2);
        book.addNewPerson(person3);

        assert book.lookupPerson("Johnson").isPresent() : "Johnson should be found in the address book";
        assert book.getEmailOf("Johnson").get().equals("steven@gmail.com"); // warning but ignore bc check is above

        assert book.lookupPerson("Smith").isPresent() : "Smith should be found in the address book";
        assert book.lookupPerson("Doe").isPresent() : "Doe should be found in the address book";
        assert (book.lookupPerson("NonExistent").isEmpty()) : "NonExistent should not be found in the address book";
    }
}

