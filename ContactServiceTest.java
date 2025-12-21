package contactservice;



import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    @Test
    public void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Amy", "Smith", "1234567890", "1 Apple St");
        service.addContact(contact);
        assertEquals(contact, service.getContact("1"));
    }

    @Test
    public void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Amy", "Smith", "1234567890", "1 Apple St");
        service.addContact(contact);
        service.deleteContact("1");
        assertNull(service.getContact("1"));
        // deleting non-existent contact should throw
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("1"));
    }

    @Test
    public void testUpdateFirstName() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Amy", "Smith", "1234567890", "1 Apple St");
        service.addContact(contact);
        service.updateFirstName("1", "Emma");
        assertEquals("Emma", service.getContact("1").getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Amy", "Smith", "1234567890", "1 Apple St");
        service.addContact(contact);
        service.updateLastName("1", "Johnson");
        assertEquals("Johnson", service.getContact("1").getLastName());
        // invalid update should throw
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("1", "ThisIsWayTooLong"));
    }

    @Test
    public void testUpdatePhone() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Amy", "Smith", "1234567890", "1 Apple St");
        service.addContact(contact);
        service.updatePhone("1", "0987654321");
        assertEquals("0987654321", service.getContact("1").getPhone());
        // invalid phone should throw
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("1", "123"));
    }

    @Test
    public void testUpdateAddress() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Amy", "Smith", "1234567890", "1 Apple St");
        service.addContact(contact);
        service.updateAddress("1", "456 Oak St");
        assertEquals("456 Oak St", service.getContact("1").getAddress());
        // invalid address should throw
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("1", null));
    }
}
