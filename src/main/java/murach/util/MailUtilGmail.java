package murach.util;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class MailUtilGmail {
    public static void SendMail(String to, String from, String subject , String body, boolean isBodyHtml)
            throws MessagingException {
//      Cấu hình thông tin máy chủ
        Properties props = new Properties();
        props.put("mail.transport.protocol", "smtps");
        props.put("mail.smtps.host", "smtp.gmail.com");
        props.put("mail.smtps.port", "465");
        props.put("mail.smtps.auth", "true");
        props.put("mail.smtps.quitwait", "false");
        Session session = Session.getDefaultInstance(props);
        session.setDebug(true);
//      Create message
        Message message = new MimeMessage(session);
        message.setSubject(subject);

        if(isBodyHtml){
            message.setContent(body, "text/html; charset=utf-8");
        }else {
            message.setText(body);
        }


//        address the message
        Address fromAddress  = new InternetAddress(from);
        Address toAddress = new InternetAddress(to);
        message.setFrom(fromAddress);
        message.setRecipient(Message.RecipientType.TO, toAddress);

//        Send message
        String email = System.getenv("MAIL_USERNAME");
        String password = System.getenv("MAIL_PASSWORD");

        Transport transport = session.getTransport();
        transport.connect(System.getenv("MAIL_USERNAME"), System.getenv("MAIL_PASSWORD"));
        transport.sendMessage(message, message.getAllRecipients());
        transport.close();

    }

}
