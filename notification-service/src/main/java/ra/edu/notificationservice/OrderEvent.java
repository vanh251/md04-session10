package ra.edu.notificationservice;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class OrderEvent {
    private String orderId;
    private String medicineId;
    private int quantity;
    private LocalDateTime timestamp;
}