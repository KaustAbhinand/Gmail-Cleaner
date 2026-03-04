This is a gmail cleaner tool - a basic one that searches by label and deletes them.
Requirements:
## Features:
- Delete emails older than X days.
- Uses IMAP
- Moves to bin
- Does NOT delete permanently
  ## Requirements:
  - Java 8+
  - jakarta.mail-2.0.1.jar
  - jakarta.activation-2.0.1.jar
  - Gmail App password
 ## Running:
 - compile - javac -cp "lib/*" src/GmailCleaner.java
 - run - java -cp "lib/*;src" GmailCleaner

## Aiming to improve by increasing the speed, will update if done so.
