public class Contact {

    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    // Constructor calls setters to keep it DRY
    // No additional generic constructor without all the variables because non can be null
    public Contact(String contactId, String firstName, String lastName, String phone, String address) {
        validateLongString(contactId, 10, "Contact ID");
        this.contactId = contactId;

        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    
    
    // Using helper methods instead of an overloaded validation to make the code more explicit while staying DRY
    private void validateLongString(String value, int lengthLimit, String fieldName) {
        validateString(value, lengthLimit, false, fieldName);
    }

    // Using helper methods instead of an overloaded validation to make the code more explicit while staying DRY
    private void validateExactString(String value, int lengthLimit, String fieldName) {
        validateString(value, lengthLimit, true, fieldName);
    }


    // factored out validation logic with meaningful error messages
    private void validateString(String value, int lengthLimit, boolean exactLength, String fieldName) {
        if (value == null) {
            throw new IllegalArgumentException(fieldName + " cannot be null");
        }
        if (exactLength) {
            if (value.length() != lengthLimit) {
                throw new IllegalArgumentException(fieldName + " must be exactly " + lengthLimit + " characters");
            }
        } else {
            if (value.length() > lengthLimit) {
                throw new IllegalArgumentException(fieldName + " cannot be longer than " + lengthLimit + " characters");
            }
        }
    }

    // Getters
    public String getContactId() {
        return contactId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    // Setters, no setContactId because it's not supposed to change
    public void setFirstName(String firstName) {
        validateLongString(firstName, 10, "First Name");
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
    	validateLongString(lastName, 10, "Last Name");
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
    	validateExactString(phone, 10, "Phone");
        if (!phone.matches("\\d+")) {
            throw new IllegalArgumentException("Phone must contain only digits");
        }
        this.phone = phone;
    }

    public void setAddress(String address) {
    	validateLongString(address, 30, "Address");
        this.address = address;
    }
}