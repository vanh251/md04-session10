package ra.edu.pharmacyservice;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderProducer orderProducer;

    public String sellMedicine(@RequestBody OrderEvent orderEvent){
        orderEvent.setOrderId(UUID.randomUUID().toString());
        orderEvent.setTimestamp(LocalDateTime.now());
        orderProducer.sendOrderEvent(orderEvent);
        return "Đã ghi nhận giao dịch và bắn sự kiện trừ kho vào Kafka!";
    }
}
