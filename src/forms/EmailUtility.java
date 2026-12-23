package forms;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;



public class EmailUtility {

  public static void sendEmail(String recipientEmail, String subject, String body)
 {
        //public static void sendEmail(String recipientEmail, String subject, String body) {
    final String senderEmail = "shaimaabdulkadir70@gmail.com"; 
    final String senderPassword = "gpczqmgjljkfbpdy";  

    Properties props = new Properties();
    props.put("mail.smtp.auth", "true");
    props.put("mail.smtp.starttls.enable", "true");
    props.put("mail.smtp.host", "smtp.gmail.com");
    props.put("mail.smtp.port", "587");

    Session session = Session.getInstance(props,
        new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, senderPassword);
            }
        });

    try {
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(senderEmail));
        message.setRecipients(
            Message.RecipientType.TO,
            InternetAddress.parse(recipientEmail)
        );
        message.setSubject(subject);      // ✅ use the subject from caller
        message.setText(body);            // ✅ use the body from caller

        Transport.send(message);
        System.out.println("Email sent successfully to " + recipientEmail);

    } catch (MessagingException e) {
        e.printStackTrace();
    }
}

    }

