
import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = sc.nextLine();


        System.out.println("Length: " + email.length());

       
        int pos = email.indexOf("@");
        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

     
        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in")) {
            System.out.println("Belongs to BMSCE");
        } else {
            System.out.println("Does not belong to BMSCE");
        }

  
        String lower = email.toLowerCase();
        System.out.println("Lowercase: " + lower);

        System.out.print("Enter prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix)) {
            System.out.println("Email starts with the prefix");
        } else {
            System.out.println("Email does not start with the prefix");
        }

      
        if (email.endsWith("bmsce.ac.in")) {
            System.out.println("Email ends with valid domain");
        } else {
            System.out.println("Email does not end with valid domain");
        }

      
        String updated = email.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated email: " + updated);

        System.out.print("Enter sequence to search: ");
        String key = sc.nextLine();

        if (email.contains(key)) {
            System.out.println("Sequence is present");
        } else {
            System.out.println("Sequence is not present");
        }

       
        String trimmed = email.trim();
        System.out.println("Trimmed email: " + trimmed);

       
        System.out.print("Enter another email: ");
        String email2 = sc.nextLine();

        if (email.trim().equalsIgnoreCase(email2.trim())) {
            System.out.println("Both emails are identical");
        } else {
            System.out.println("Emails are different");
        }

        sc.close();
    }
}
