
import java.util.HashMap;
import java.util.Map;

public class ContactService {

    // Store contacts using their unique IDs
    private final Map<String, Contact> contacts;

    // Constructor
    public ContactService() {
        contacts = new HashMap<>();
    }

    // Add a new contact
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException(
                "Contact cannot be null");
        }

        String contactId = contact.getContactId();

        if (contacts.containsKey(contactId)) {
            throw new IllegalArgumentException(
                "Contact ID already exists");
        }

        contacts.put(contactId, contact);
    }

    // Delete an existing contact by ID
    public void deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException(
                "Contact ID not found");
        }

        contacts.remove(contactId);
    }

    // Update a contact's first name
    public void updateFirstName(String contactId,
                                String firstName) {
        Contact contact = getContact(contactId);
        contact.setFirstName(firstName);
    }

    // Update a contact's last name
    public void updateLastName(String contactId,
                               String lastName) {
        Contact contact = getContact(contactId);
        contact.setLastName(lastName);
    }

    // Update a contact's phone number
    public void updatePhone(String contactId,
                            String phone) {
        Contact contact = getContact(contactId);
        contact.setPhone(phone);
    }

    // Update a contact's address
    public void updateAddress(String contactId,
                              String address) {
        Contact contact = getContact(contactId);
        contact.setAddress(address);
    }

    // Retrieve a contact by ID
    public Contact getContact(String contactId) {
        Contact contact = contacts.get(contactId);

        if (contact == null) {
            throw new IllegalArgumentException(
                "Contact ID not found");
        }

        return contact;
    }
}
