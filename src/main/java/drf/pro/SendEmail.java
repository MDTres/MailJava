package drf.pro;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import java.io.File;
import java.util.Properties;

public class SendEmail {

    public void mandarCorreo() {
        // El correo gmail de envío
        String correoEnvia = "davidromeroforcada@gmail.com";
        String claveCorreo = "vqty bbvh gexa shyd";

        // La configuración para enviar correo
        Properties properties = new Properties();
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.ssl.protocols", "TLSv1.2");
        properties.put("mail.smtp.ssl.trust", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.user", correoEnvia);
        properties.put("mail.password", claveCorreo);

        // Obtener la sesion
        Session session = Session.getInstance(properties, null);

        try {
            // Crear el cuerpo del mensaje
            MimeMessage mimeMessage = new MimeMessage(session);

            // Agregar quien envía el correo
            mimeMessage.setFrom(new InternetAddress(correoEnvia));

            // Los destinatarios
            InternetAddress[] internetAddresses = {
                    new InternetAddress("theliongamer86@gmail.com")};

            // Agregar los destinatarios al mensaje
            mimeMessage.setRecipients(Message.RecipientType.TO,
                    internetAddresses);

            // Agregar el asunto al correo
            mimeMessage.setSubject("Prueba de envio desde aplicacion Java2");


            // Mensaje en HTML
            MimeBodyPart pruebaHTML = new MimeBodyPart();
            pruebaHTML.setContent(
                    "<html>" +
                            "<body>" +
                            "<h1>Prueba</h1>" +
                            "<p>Esto es una prueba de mensaje SMTP con HTML</p>" +
                            "</body>" +
                            "</html>",
                    "text/html; charset=utf-8"
            );
            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(pruebaHTML);

            // Archivo adjunto
            MimeBodyPart adjunto = new MimeBodyPart();
            adjunto.attachFile(new File("C:/Users/david/OneDrive/Pictures/Screenshots/e3ce416d-ed6f-4695-b972-2e10c21debf7.jpg"));
            multipart.addBodyPart(adjunto);

            // Agregar el multipart al cuerpo del mensaje
            mimeMessage.setContent(multipart);

            // Enviar el mensaje
            Transport transport = session.getTransport("smtp");
            transport.connect(correoEnvia, claveCorreo);
            transport.sendMessage(mimeMessage, mimeMessage.getAllRecipients());
            transport.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        System.out.println("Acabo de enviar un correo desde " + correoEnvia);
    }

    public static void main(String[] args) {
        SendEmail correoTexto = new SendEmail();
        correoTexto.mandarCorreo();
    }
}