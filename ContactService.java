import java.util.ArrayList;
import java.util.List;

public class ContactService {

    // In-memory data structure, no database
    private List<Contact> contactList = new ArrayList<>();

    // Contact ID lookup used as a helper method for updates as well as public so it can be used in JUNIT tests
    public Contact getContact(String contactId) {
        for (Contact contact : contactList) {
            if (contact.getContactId().equals(contactId)) {
                return contact;
            }
        }
        throw new IllegalArgumentException("Contact ID not found");
    }

    // Adding new non null Contacts
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        
        // ensure unique contact IDs
        for (Contact existingContact : contactList) {
            if (existingContact.getContactId().equals(contact.getContactId())) {
                throw new IllegalArgumentException("Contact ID not unique, already exists");
            }
        }
        
        contactList.add(contact);
    }

    // Drop
    public void deleteContact(String contactId) {
        Contact contact = getContact(contactId); 
        contactList.remove(contact);
    }

    // Update, no validations needed as the Contact class handles that
    public void updateFirstName(String contactId, String firstName) {
        Contact contact = getContact(contactId);
        contact.setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        Contact contact = getContact(contactId);
        contact.setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        Contact contact = getContact(contactId);
        contact.setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        Contact contact = getContact(contactId);
        contact.setAddress(address);
    }
}