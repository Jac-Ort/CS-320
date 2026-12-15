
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService contactService;

    // Create a fresh service before each test
    @BeforeEach
    public void setUp() {
        contactService = new ContactService();
    }

    // Verify that a contact can be added
    @Test
    public void testAddContact() {
        Contact contact = new Contact(
            "1001", "John", "Smith",
            "1234567890", "123 Main Street");

        contactService.addContact(contact);

        assertEquals("John",
            contactService.getContact("1001").getFirstName());
    }

    // Verify that duplicate IDs are rejected
    @Test
    public void testDuplicateContactId() {
        Contact contact1 = new Contact(
            "1001", "John", "Smith",
            "1234567890", "123 Main Street");

        Contact contact2 = new Contact(
            "1001", "Jane", "Doe",
            "0987654321", "456 Oak Street");

        contactService.addContact(contact1);

        assertThrows(IllegalArgumentException.class,
            () -> contactService.addContact(contact2));
    }

    // Verify that null contacts cannot be added
    @Test
    public void testAddNullContact() {
        assertThrows(IllegalArgumentException.class,
            () -> contactService.addContact(null));
    }

    // Verify that a contact can be deleted by ID
    @Test
    public void testDeleteContact() {
        Contact contact = new Contact(
            "1001", "John", "Smith",
            "1234567890", "123 Main Street");

        contactService.addContact(contact);
        contactService.deleteContact("1001");

        assertThrows(IllegalArgumentException.class,
            () -> contactService.getContact("1001"));
    }

    // Verify that deleting a missing contact is rejected
    @Test
    public void testDeleteNonexistentContact() {
        assertThrows(IllegalArgumentException.class,
            () -> contactService.deleteContact("9999"));
    }

    // Verify that the first name can be updated
    @Test
    public void testUpdateFirstName() {
        Contact contact = new Contact(
            "1001", "John", "Smith",
            "1234567890", "123 Main Street");

        contactService.addContact(contact);
        contactService.updateFirstName("1001", "Jane");

        assertEquals("Jane",
            contactService.getContact("1001").getFirstName());
    }

    // Verify that the last name can be updated
    @Test
    public void testUpdateLastName() {
        Contact contact = new Contact(
            "1001", "John", "Smith",
            "1234567890", "123 Main Street");

        contactService.addContact(contact);
        contactService.updateLastName("1001", "Doe");

        assertEquals("Doe",
            contactService.getContact("1001").getLastName());
    }

    // Verify that the phone number can be updated
    @Test
    public void testUpdatePhone() {
        Contact contact = new Contact(
            "1001", "John", "Smith",
            "1234567890", "123 Main Street");

        contactService.addContact(contact);
        contactService.updatePhone("1001", "0987654321");

        assertEquals("0987654321",
            contactService.getContact("1001").getPhone());
    }

    // Verify that the address can be updated
    @Test
    public void testUpdateAddress() {
        Contact contact = new Contact(
            "1001", "John", "Smith",
            "1234567890", "123 Main Street");

        contactService.addContact(contact);
        contactService.updateAddress("1001", "456 Oak Street");

        assertEquals("456 Oak Street",
            contactService.getContact("1001").getAddress());
    }

    // Verify that invalid updates are rejected
    @Test
    public void testInvalidUpdate() {
        Contact contact = new Contact(
            "1001", "John", "Smith",
            "1234567890", "123 Main Street");

        contactService.addContact(contact);

        assertThrows(IllegalArgumentException.class,
            () -> contactService.updateFirstName(
                "1001", "Christopher"));

        assertThrows(IllegalArgumentException.class,
            () -> contactService.updatePhone(
                "1001", "12345"));
    }

    // Verify that missing contact IDs cannot be updated
    @Test
    public void testUpdateNonexistentContact() {
        assertThrows(IllegalArgumentException.class,
            () -> contactService.updateFirstName(
                "9999", "Jane"));
    }
}
