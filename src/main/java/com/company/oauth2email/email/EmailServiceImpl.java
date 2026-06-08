package com.company.oauth2email.email;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Value("${app.name}")
    private String appName;

    @Override
    @Async
    public void sendLoginNotification(String toEmail, String userName) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(fromEmail);
            helper.setTo(toEmail);
            helper.setSubject("Tizimga kirish xabarnomasi");

            // Vazifada berilgan format:
            // "Ushbu akkount {ixtiyoriy nom} tizimdan avtorizatsiyadan o'tdi"
            String text = "Ushbu akkount " + appName + " tizimdan avtorizatsiyadan o'tdi";

            helper.setText(buildHtml(text, userName), true);
            mailSender.send(message);

            log.info("[EMAIL] Sent to: {} | message: {}", toEmail, text);

        } catch (MessagingException e) {
            log.error("[EMAIL] Failed to send to {}: {}", toEmail, e.getMessage());
        }
    }

    private String buildHtml(String mainMessage, String userName) {
        return """
                <!DOCTYPE html>
                <html lang="uz">
                <head><meta charset="UTF-8"></head>
                <body style="font-family:Arial,sans-serif;background:#f4f4f4;padding:40px;">
                  <div style="max-width:560px;margin:auto;background:#fff;border-radius:8px;
                              box-shadow:0 2px 8px rgba(0,0,0,.1);overflow:hidden;">
                    <div style="background:#1E3A5F;padding:28px;text-align:center;">
                      <h2 style="color:#fff;margin:0;">🔐 Kirish xabarnomasi</h2>
                    </div>
                    <div style="padding:32px;color:#333;">
                      <p>Hurmatli <strong>%s</strong>,</p>
                      <div style="background:#EBF3FB;border-left:4px solid #2E6DA4;
                                  padding:18px;border-radius:4px;font-size:15px;
                                  color:#1E3A5F;font-weight:bold;margin:20px 0;">
                        %s
                      </div>
                      <p style="color:#666;font-size:13px;">
                        Agar bu siz bo'lmasangiz, administrator bilan bog'laning.
                      </p>
                    </div>
                  </div>
                </body>
                </html>
                """.formatted(userName, mainMessage);
    }
}
