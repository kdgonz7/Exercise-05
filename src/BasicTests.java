import java.util.Optional;

// Tests
public class BasicTests {
    public static void testAddingPersonAndLookup() {
        AddressBook book = new AddressBook();
        book.addNewPerson("Alice", "alice.com");

        Optional<Person> alice = book.lookupPerson("Alice");
        assert alice.isPresent(): "Alice should be found in the address book";
        assert alice.get().name().equals("Alice") : "Alice's name should be correct";
    }
}
