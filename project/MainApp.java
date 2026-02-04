package project;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {
    	 Scanner sc = new Scanner(System.in);


        ContactManager cm = new ContactManager();
        SOSActions sos = new SOSActions();
       
        while (true) {
            System.out.println("\n=== Emergency SOS App ===");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Fake Call");
            System.out.println("6. Send Location");
            System.out.println("7. Send SOS Alert");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Phone: ");
                    String phone = sc.next();

                    cm.addContact(new Contact(name, phone));
                    break;

                case 2:
                    cm.viewContacts();
                    break;

                case 3:
                    cm.viewContacts();
                    System.out.print("Enter Contact Number to Update: ");
                    int uIndex = sc.nextInt() - 1;

                    System.out.print("Enter New Name: ");
                    String newName = sc.next();

                    System.out.print("Enter New Phone Number: ");
                    String newPhone = sc.next();

                    cm.updateContact(uIndex, newName, newPhone);
                    break;

                case 4:
                    cm.viewContacts();
                    System.out.print("Enter Contact Number to Delete: ");
                    int dIndex = sc.nextInt() - 1;

                    cm.deleteContact(dIndex);
                    break;

                case 5:
                    sos.fakeCall();
                    break;

                case 6:
                    sos.sendLocation();
                    break;

                case 7:
                    sos.sendAlertMsg();
                    break;

                case 8:
                    System.out.println("Exiting App...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
