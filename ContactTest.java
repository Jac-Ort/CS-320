
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ContactTest {

    // Verify that a valid contact can be created
    @Test
    public void testValidContact() {
        Contact contact = new Contact(
            "12345", "John", "Smith",
            "1234567890", "123 Main Street");

        assertEquals("12345", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    // Contact ID must not be null or exceed 10 characters
    @Test
    public void testInvalidContactId() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "John", "Smith",
                "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "John", "Smith",
                "1234567890", "123 Main Street"));
    }

    // First name must not be null or exceed 10 characters
    @Test
    public void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", null, "Smith",
                "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "Christopher", "Smith",
                "1234567890", "123 Main Street"));
    }

    // Last name must not be null or exceed 10 characters
    @Test
    public void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", null,
                "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Longlastname",
                "1234567890", "123 Main Street"));
    }

    // Phone number must contain exactly 10 digits
    @Test
    public void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Smith",
                null, "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Smith",
                "123456789", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Smith",
                "12345678901", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Smith",
                "12345abcde", "123 Main Street"));
    }

    // Address must not be null or exceed 30 characters
    @Test
    public void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Smith",
                "1234567890", null));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Smith",
                "1234567890",
                "1234567890123456789012345678901"));
    }

    // Verify that fields can be updated
    @Test
    public void testContactSetters() {
        Contact contact = new Contact(
            "12345", "John", "Smith",
            "1234567890", "123 Main Street");

        contact.setFirstName("Jane");
        contact.setLastName("Doe");
        contact.setPhone("0987654321");
        contact.setAddress("456 Oak Street");

        assertEquals("Jane", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("0987654321", contact.getPhone());
        assertEquals("456 Oak Street", contact.getAddress());

        // Contact ID must remain unchanged
        assertEquals("12345", contact.getContactId());
    }

    // Invalid updates must be rejected
    @Test
    public void testInvalidSetters() {
        Contact contact = new Contact(
            "12345", "John", "Smith",
            "1234567890", "123 Main Street");

        assertThrows(IllegalArgumentException.class,
            () -> contact.setFirstName(null));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setLastName("Longlastname"));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setPhone("12345"));

        assertThrows(IllegalArgumentException.class,
                () -> contact.setAddress(null));
        }

        // Verify that maximum field lengths are accepted
        @Test
        public void testMaximumFieldLengths() {
            String contactId = "1234567890";
            String firstName = "A".repeat(10);
            String lastName = "B".repeat(10);
            String phone = "1234567890";
            String address = "C".repeat(30);

            Contact contact = new Contact(
                contactId, firstName, lastName, phone, address);

            assertEquals(contactId, contact.getContactId());
            assertEquals(firstName, contact.getFirstName());
            assertEquals(lastName, contact.getLastName());
            assertEquals(phone, contact.getPhone());
            assertEquals(address, contact.getAddress());
        }

        // Verify that the contact ID cannot be modified
        @Test
        public void testContactIdCannotBeUpdated()
                throws NoSuchFieldException {

            assertTrue(java.lang.reflect.Modifier.isFinal(
                Contact.class.getDeclaredField("contactId")
                    .getModifiers()));
        }
    }
