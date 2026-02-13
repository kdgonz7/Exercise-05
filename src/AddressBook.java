import java.util.HashMap;
import java.util.Optional;

public class AddressBook {
    private static final HashMap<String, Person> bookInternal = new java.util.HashMap<>();

    public AddressBook() {}

    /// <summary>
    /// This function adds a new person into the book-internal lookup.
    /// </summary>
    public void addNewPerson(String name, String emailAddress) {
        bookInternal.put(name, new Person(name, emailAddress));
    }

    public void addNewPerson(Person p) {
        bookInternal.put(p.name(), p);
    }


    /// <summary>
    /// The basic lookup function for the Address book class. It takes in one name and binds to the result of the hashmap <code>.get()</code>
    /// </summary>
    ///  TODO: Return something other than null
    public Optional<Person> lookupPerson(String name) {
        return Optional.ofNullable(bookInternal.get(name));
    }

    /// <summary>
    /// <h2>Email Getter</h2>
    /// Provides the email associated with the name provided.
    /// It uses lookupPerson to get the Person object and accesses one of the properties.
    /// </summary>
    public Optional<String> getEmailOf(String name) {
        Person p = bookInternal.get(name);
        if (p != null) {
            return Optional.of(p.emailAddress());
        } else {
            return Optional.empty(); // or throw an exception, depending on your design choice
        }
    }

    /// <summary>
    /// <h2>Name Getter</h2>
    /// Provides the name associated with the name provided.
    ///
    /// This function is costly at <code>O(n)</code> where n = <code>bookInternal.length</code>. Unless for display purposes, using lookupPerson() is better.
    /// </summary>
    public Optional<String> getNameOf(String email) {
        for (Person p : bookInternal.values()) {
            if (p.emailAddress().equals(email)) {
                return Optional.of(p.name());
            }
        }
        return Optional.empty(); // or throw an exception, depending on your design choice
    }
}