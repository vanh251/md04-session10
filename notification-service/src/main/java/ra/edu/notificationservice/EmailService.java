package ra.edu.notificationservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOrderConfirmation(String toEmail, String orderId, String medicineId, int quantity) {
        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);
        message.setSubject("Xác nhận đơn hàng - Pharma Medicine");

        String content = "Cảm ơn bạn đã đặt hàng tại Pharma Medicine:\n"
                + "Mã đơn hàng: " + orderId + "\n"
                + "Mã thuốc: " + medicineId + "\n"
                + "Số lượng: " + quantity + "\n"
                + "Trạng thái: Đang chuẩn bị giao hàng.";

        message.setText(content);

        mailSender.send(message);
        System.out.println("Đã gửi thông báo tới email khách hàng: " + toEmail);
    }
}
