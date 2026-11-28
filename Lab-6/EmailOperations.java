import java.util.Scanner;

class EmailOperations {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student email: ");
        String email = sc.nextLine();

        
        System.out.println("Length: " + email.length());

        
        int pos = email.indexOf('@');
        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

       
        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in"))
            System.out.println("Belongs to BMSCE");
        else
            System.out.println("Does not belong to BMSCE");

        
        String lower = email.toLowerCase();
        System.out.println("Lowercase: " + lower);

       
        System.out.print("Enter prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix))
            System.out.println("Email starts with prefix");
        else
            System.out.println("Email does not start with prefix");

        
        if (lower.endsWith("bmsce.ac.in"))
            System.out.println("Valid domain ending");
        else
            System.out.println("Invalid domain ending");

        
        String updated = lower.replace("bmsce.ac.in",
                                      "cse.bmsce.ac.in");
        System.out.println("Updated email: " + updated);

        
        System.out.print("Enter sequence to search: ");
        String search = sc.nextLine();

        if (lower.contains(search))
            System.out.println("Sequence found");
        else
            System.out.println("Sequence not found");

        
        String trimmed = email.trim();
        System.out.println("Trimmed email: " + trimmed);

        
        System.out.print("Enter another email: ");
        String email2 = sc.nextLine();

        if (email.trim().equalsIgnoreCase(email2.trim()))
            System.out.println("Emails are identical");
        else
            System.out.println("Emails are different");
        System.out.println("Lekhan K.M (1WN25CS123)\n");

        sc.close();
    }
}
