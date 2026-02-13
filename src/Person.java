public record Person(String name, String emailAddress) {
    public String toString() {
        return name + " <" + emailAddress + ">";
    }
}
