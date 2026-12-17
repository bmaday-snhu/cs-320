import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    // Set up existing service that will run before every test
    @BeforeEach
    public void setUp() {
        service = new ContactService();
        contact = new Contact("1", "Brandon", "Maday", "8043161431", "252 Knowhere");
    }

    // Testing the ability to lookup a contact, which is used in all other tests to verify other code
    @Test
    public void testGetContactSuccess() {
        service.addContact(contact);
        Contact foundContact = service.getContact("1");
        
        assertNotNull(foundContact);
        assertEquals("1", foundContact.getContactId());
        assertEquals("Brandon", foundContact.getFirstName());
    }

    @Test
    public void testGetContactNotFound() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.getContact("999");
        });
    }
    
    // Testing adds
    
    @Test
    public void testAddContact() {
        service.addContact(contact);
        assertNotNull(service.getContact("1"));
        assertEquals("Brandon", service.getContact("1").getFirstName());
    }

    @Test
    public void testAddDuplicateContactId() {
        service.addContact(contact);
        Contact duplicate = new Contact("1", "Brandon", "Maday", "8043161431", "252 Knowhere");
        
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(duplicate);
        });
    }

    @Test
    public void testAddNullContact() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(null);
        });
    }
    
    // Testing drops

    @Test
    public void testDeleteContact() {
        service.addContact(contact);
        service.deleteContact("1");
        
        assertThrows(IllegalArgumentException.class, () -> {
            service.getContact("1");
        });
    }

    @Test
    public void testDeleteNonExistentContact() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("123456");
        });
    }

    
    // Testing updates
    @Test
    public void testUpdateFirstName() {
        service.addContact(contact);
        service.updateFirstName("1", "Jane");
        assertEquals("Jane", service.getContact("1").getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        service.addContact(contact);
        service.updateLastName("1", "Smith");
        assertEquals("Smith", service.getContact("1").getLastName());
    }

    @Test
    public void testUpdatePhone() {
        service.addContact(contact);
        service.updatePhone("1", "0987654321");
        assertEquals("0987654321", service.getContact("1").getPhone());
    }

    @Test
    public void testUpdateAddress() {
        service.addContact(contact);
        service.updateAddress("1", "99 My Place");
        assertEquals("99 My Place", service.getContact("1").getAddress());
    }

    @Test
    public void testUpdateNonExistentContact() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("999", "Heather");
        });
    }
}