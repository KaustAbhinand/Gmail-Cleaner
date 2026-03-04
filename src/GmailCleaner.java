import jakarta.mail.*;
import jakarta.mail.search.*;
import java.util.*;

public class GmailCleaner {

    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Gmail address: ");
            String email = sc.nextLine();

            System.out.print("Enter App Password: ");
            String password = sc.nextLine();

            System.out.print("Delete emails older than how many days? ");
            int days = sc.nextInt();

            Properties props = new Properties();
            props.put("mail.store.protocol", "imaps");

            Session session = Session.getInstance(props);
            Store store = session.getStore("imaps");

            store.connect("imap.gmail.com", email, password);

            Folder inbox = store.getFolder("INBOX");
            inbox.open(Folder.READ_WRITE);

            Folder trash = store.getFolder("[Gmail]/Bin");

            long cutoff = System.currentTimeMillis() - (days * 24L * 60 * 60 * 1000);
            Date cutoffDate = new Date(cutoff);

            SearchTerm olderThan = new ReceivedDateTerm(ComparisonTerm.LT, cutoffDate);
            Message[] messages = inbox.search(olderThan);
            
            // Prefecth message data in bulk to speed up processing
            FetchProfile fp = new FetchProfile();
            fp.add(FetchProfile.Item.FLAGS);
            fp.add(FetchProfile.Item.ENVELOPE);
            inbox.fetch(messages, fp);

            System.out.println("Found " + messages.length + " emails.");

            sc.nextLine(); // clear buffer
            System.out.print("Proceed with deletion? (y/n): ");
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                int batchSize = 30;
                int deleted = 0;


                for (int i = 0; i < messages.length; i += batchSize) {
                    int end = Math.min(i + batchSize, messages.length);
                    Message[] batch = Arrays.copyOfRange(messages, i, end);
                    inbox.copyMessages(batch, trash);
                    deleted += batch.length;
                    System.out.println("Processed " + deleted + "/" + messages.length + " emails...");
       }
                
                inbox.close(false);  // expunge
                System.out.println("Emails deleted successfully! :D");
            }
            
            else {
                
            inbox.close(false);
            System.out.println("Operation cancelled.");
            }

            store.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}