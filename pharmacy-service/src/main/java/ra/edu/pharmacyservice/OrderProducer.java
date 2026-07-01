package ra.edu.pharmacyservice;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderProducer {
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public void sendOrderEvent(OrderEvent orderEvent) {
        kafkaTemplate.send("medicine-stock-events", orderEvent.getMedicineId(), orderEvent);
        System.out.println("Bắn thành công sự kiện đơn hàng: " + orderEvent.getOrderId() + " vào Kafka!");
    }
}
