package ra.edu.notificationservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    @Autowired
    private EmailService emailService;

    @KafkaListener(topics = "medicine-stock-events", groupId = "notification-group")
    public void listenForNotifications(OrderEvent event) {
        System.out.println("🔔 [NOTIFICATION-SERVICE] Nhận sự kiện đơn hàng: " + event.getOrderId());
        String customerEmail = "huongcaoha1995@gmail.com";

        try {
            emailService.sendOrderConfirmation(
                    customerEmail,
                    event.getOrderId(),
                    event.getMedicineId(),
                    event.getQuantity()
            );
            System.out.println("Hóa đơn cho đơn hàng " + event.getOrderId() + " đã được gửi tới khách hàng.");
        } catch (Exception e) {
            System.err.println("Lỗi khi gửi email: " + e.getMessage());
        }
    }
}