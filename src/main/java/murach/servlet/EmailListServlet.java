package murach.servlet;

import jakarta.mail.MessagingException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import murach.model.business.User;
import murach.model.data.UserDB;
import murach.util.MailUtilGmail;

import java.io.IOException;

@WebServlet("/EmailList")
public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost (HttpServletRequest req , HttpServletResponse rep)
        throws ServletException, IOException{

        String url = "/index.jsp";
        String action = req.getParameter("action");

        if( action == null ){
            action = "join";
        }

        if(action.equals("join") ){
            url = "/index.jsp";
        }else if( action.equals("add") ){
            String email = req.getParameter("email");
            String firstName = req.getParameter("firstName");
            String lastName = req.getParameter("lastName");

            String message;

            User user = new User(email, firstName, lastName);

            if( UserDB.emailExist(email)){
                message = "This email address already exists.<br>" +
                        "Please enter another email address.";

                url = "/index.jsp";

            }else {
                message = "";
                url = "/thanks.jsp";
                UserDB.Insert(user);
            }

            String to = email;
            String from = "letrongnghia2116@gmail.com";
            String subject = "Welcom to Email List, My name is nghia";
            String body = "dear" + firstName + "\n\n"
                    + "Thanks for joining our email list. "
                    + "We'll make sure to send "
                    + "you announcements about new products "
                    + "and promotions.\n"
                    + "Have a great day and thanks again!\n\n"
                    + "Kelly Slivkoff\n"
                    + "Mike Murach & Associates";
            boolean isBodyHtml = false;
            try {
                MailUtilGmail.SendMail(to, from, subject, body, isBodyHtml);

            }catch (MessagingException e) {
                String errorMessage
                        = "ERROR: Unable to send email. "
                        + "Check Tomcat logs for details.<br>"
                        + "NOTE: You may need to configure your system "
                        + "as described in chapter 14.<br>"
                        + "ERROR MESSAGE: " + e.getMessage();
                req.setAttribute("errorMessage", errorMessage);
                this.log(
                        "Unable to send email. \n"
                                + "Here is the email you tried to send: \n"
                                + "=====================================\n"
                                + "TO: " + email + "\n"
                                + "FROM: " + from + "\n"
                                + "SUBJECT: " + subject + "\n\n"
                                + body + "\n\n");
            }
            url = "/thanks.jsp";

            req.setAttribute("user", user);
            req.setAttribute("message", message);
        }

        getServletContext().getRequestDispatcher(url).forward(req,rep);
        }
}
