import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

	// ---- SUCCESSES ----
	// Test Making new Contact Success
	
	// All short
    @Test
    public void testNewContactSuccess() {
        Contact contact = new Contact("1", "Brandon", "Maday", "8043161431", "252 Knowhere");
        assertEquals("1", contact.getContactId());
        assertEquals("Brandon", contact.getFirstName());
        assertEquals("Maday", contact.getLastName());
        assertEquals("8043161431", contact.getPhone());
        assertEquals("252 Knowhere", contact.getAddress());
    }
    
    // All exactly 10 or 30, (edge case testing)
    @Test
    public void testNewContactSuccessEdge() {
        Contact contact = new Contact("0123456789", "Brandon000", "Maday00000", "8043161431", "252 Knowhere000000000000000000");
        assertEquals("0123456789", contact.getContactId());
        assertEquals("Brandon000", contact.getFirstName());
        assertEquals("Maday00000", contact.getLastName());
        assertEquals("8043161431", contact.getPhone());
        assertEquals("252 Knowhere000000000000000000", contact.getAddress());
    }

    
    @Test
    public void testSettersSuccess() {
    	Contact contact = new Contact("1", "Brandon", "Maday", "8043161431", "252 Knowhere");
        
        contact.setFirstName("Heather");
        contact.setLastName("Wakefield");
        contact.setPhone("1234567890");
        contact.setAddress("123 My Place");

        assertEquals("Heather", contact.getFirstName());
        assertEquals("Wakefield", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 My Place", contact.getAddress());
    }
    
	// ---- ERRORS ----
    
    
    // Test Nulls on creation of new contact
    
    @Test
    public void testNullContactId() {
        assertThrows(IllegalArgumentException.class, () -> {
        	new Contact(null, "Brandon", "Maday", "8043161431", "252 Knowhere");
        });
    }
    
    @Test
    public void testNullFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("1", null, "Maday", "8043161431", "252 Knowhere");
        });
    }
    
    @Test
    public void testNullLasttName() {
        assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("1", "Brandon", null, "8043161431", "252 Knowhere");
        });
    }
    
    @Test
    public void testNullPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("1", "Brandon", "Maday", null, "252 Knowhere");
        });
    }

    @Test
    public void testNullAddress() {
    	
        assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("1", "Brandon", "Maday", "8043161431", null);
        });
    }
    
    // Test Nulls with setters
    
    @Test
    public void testNullSetFirstName() {
    	Contact contact = new Contact("1", "Brandon", "Maday", "8043161431", "252 Knowhere");
    	assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName(null);
        });
    }
    
    @Test
    public void testNullSetLastName() {
    	Contact contact = new Contact("1", "Brandon", "Maday", "8043161431", "252 Knowhere");
    	assertThrows(IllegalArgumentException.class, () -> {
            contact.setLastName(null);
        });
    }
    
    @Test
    public void testNullSetPhone() {
    	Contact contact = new Contact("1", "Brandon", "Maday", "8043161431", "252 Knowhere");
    	assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone(null);
        });
    }
    
    @Test
    public void testNullSeAddress() {
    	Contact contact = new Contact("1", "Brandon", "Maday", "8043161431", "252 Knowhere");
    	assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress(null);
        });
    }
    
    // Test invalid lengths on create
    @Test
    public void testLengthContactId() {
    	assertThrows(IllegalArgumentException.class, () -> {
    		new Contact("0123456789123456789", "Brandon", "Maday", "8043161431", "252 Knowhere");
        });
    }   
    
    @Test
    public void testLengthFirstName() {
    	assertThrows(IllegalArgumentException.class, () -> {
    		new Contact("1", "BobWeHadABabyItsABoy", "Maday", "8043161431", "252 Knowhere");
        });
    }   

    @Test
    public void testLengthLastName() {
    	assertThrows(IllegalArgumentException.class, () -> {
    		new Contact("1", "Brandon", "BobWeHadABabyItsABoy", "8043161431", "252 Knowhere");
        });
    }  

    @Test
    public void testLengthPhoneShort() {
    	assertThrows(IllegalArgumentException.class, () -> {
    		new Contact("1", "Brandon", "Maday", "123", "252 Knowhere");
        });
    } 

    @Test
    public void testLengthPhoneLong() {
    	assertThrows(IllegalArgumentException.class, () -> {
    		new Contact("1", "Brandon", "Maday", "123456789789789789", "252 Knowhere");
        });
    } 

    @Test
    public void testLengthAddress() {
    	assertThrows(IllegalArgumentException.class, () -> {
    		new Contact("1", "Brandon", "Maday", "8043161431", "252 Knowhere and now it is really long to test 30 characters and things");
        });
    } 
    
    // Test invalid phone type for creator or setter
    @Test
    public void testPhoneNonDigits() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "Brandon", "Maday", "80431614a1", "252 Knowhere");
        });
    }

    @Test
    public void testSetPhoneNonDigits() {
        Contact contact = new Contact("1", "Brandon", "Maday", "8043161431", "252 Knowhere");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone("80431614a1");
        });
    }
    
    // Test invalid lengths with setters
    @Test
    public void testBadSetFirstName() {
    	Contact contact = new Contact("1", "Brandon", "Maday", "8043161431", "252 Knowhere");
    	assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName("BobWeHadABabyItsABoy");
        });
    }
    
    @Test
    public void testBadSetLastName() {
    	Contact contact = new Contact("1", "Brandon", "Maday", "8043161431", "252 Knowhere");
    	assertThrows(IllegalArgumentException.class, () -> {
            contact.setLastName("BobWeHadABabyItsABoy");
        });
    }
    
    @Test
    public void testShortSetPhone() {
    	Contact contact = new Contact("1", "Brandon", "Maday", "8043161431", "252 Knowhere");
    	assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone("123");
        });
    }
    
    @Test
    public void testLongSetPhone() {
    	Contact contact = new Contact("1", "Brandon", "Maday", "8043161431", "252 Knowhere");
    	assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone("123456789789789789");
        });
    }
    
    @Test
    public void testBadSeAddress() {
    	Contact contact = new Contact("1", "Brandon", "Maday", "8043161431", "252 Knowhere");
    	assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress("252 Knowhere and now it is really long to test 30 characters and things");
        });
    }
    
}