public class Main {
    public static void main(String[] args) {
        Phonebook phonebook = new Phonebook();

        phonebook.add("Manyashin", "+79204557278");
        phonebook.add("Manyashin", "+79515496706");

        for (String phoneNumber : phonebook.get("Manyashin")) {
            System.out.println(phoneNumber);
        }
    }
}