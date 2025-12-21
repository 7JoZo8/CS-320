package contactservice;

import java.util.HashMap;
import java.util.Map;

public class ContactService {

	//hashmap stores contacts using unique contactID as the key
    private Map<String, Contact> contacts = new HashMap<>();

   
    public void addContact(Contact contact) {
        if (contacts.containsKey(contact.getContactId()))
            throw new IllegalArgumentException("Duplicate ID");

        contacts.put(contact.getContactId(), contact);
    }

    public void deleteContact(String contactId) {
        if (!contacts.containsKey(contactId))
            throw new IllegalArgumentException("Contact does not exist");

        contacts.remove(contactId);
    }

    public void updateFirstName(String contactId, String newFirst) {
        Contact contact = contacts.get(contactId);
        if (contact == null)
            throw new IllegalArgumentException("Contact not found");
        contact.setFirstName(newFirst);
    }

    public void updateLastName(String contactId, String newLast) {
        Contact contact = contacts.get(contactId);
        if (contact == null)
            throw new IllegalArgumentException("Contact not found");
        contact.setLastName(newLast);
    }

    public void updatePhone(String contactId, String newPhone) {
        Contact contact = contacts.get(contactId);
        if (contact == null)
            throw new IllegalArgumentException("Contact not found");
        contact.setPhone(newPhone);
    }

    public void updateAddress(String contactId, String newAddress) {
        Contact contact = contacts.get(contactId);
        if (contact == null)
            throw new IllegalArgumentException("Contact not found");
        contact.setAddress(newAddress);
    }

    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }
}