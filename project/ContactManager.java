
package project;

import java.util.ArrayList;

public class ContactManager {

    private ArrayList<Contact> contacts = new ArrayList<>();

    public void addContact(Contact c) {
        contacts.add(c);
        System.out.println("Contact Added!");
    }

    public void viewContacts() {
    	
        if (contacts.isEmpty()) {
        	
            System.out.println("No contacts available.");
            return;
        }

        System.out.println("Emergency Contact List:");
        for (int i = 0; i < contacts.size(); i++) {
            Contact c = contacts.get(i);
            System.out.println((i + 1) + ". " + c.getName() + " - " + c.getPhone());
        }
    }

    public void updateContact(int index, String newName, String newPhone) {
        if (index < 0 || index >= contacts.size()) {
            System.out.println("Invalid Contact Index!");
            return;
        }

        Contact c = contacts.get(index);
        c.setName(newName);
        c.setPhone(newPhone);
        System.out.println("Contact Updated!");
    }

    public void deleteContact(int index) {
        if (index < 0 || index >= contacts.size()) {
            System.out.println("Invalid Contact Index!");
            return;
        }

        contacts.remove(index);
        System.out.println("Contact Deleted!");
    }

    public ArrayList<Contact> getContacts() {
        return contacts;
    }
}

