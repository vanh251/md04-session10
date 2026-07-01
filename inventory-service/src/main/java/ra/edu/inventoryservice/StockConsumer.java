package ra.edu.inventoryservice;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StockConsumer {
    private ProductRepository productRepository;

    @KafkaListener(topics = "medicine-stock-events", groupId = "inventory-group")
    public void listenOrderEvent(OrderEvent event) {

        System.out.println(" [INVENTORY-SERVICE] Đã nhận sự kiện đơn hàng: " + event.getOrderId());
        System.out.println(" Đang trừ kho cho mã thuốc: " + event.getMedicineId() + " (Số lượng: " + event.getQuantity() + ")");

        try {
            productRepository.reduceStock(event.getMedicineId(), event.getQuantity());
            System.out.println(" [INVENTORY-SERVICE] Trừ kho thành công!");
        } catch (Exception e) {
            System.err.println(" [INVENTORY-SERVICE] Lỗi khi trừ kho: " + e.getMessage());
        }
    }
}
