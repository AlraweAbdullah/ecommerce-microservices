package be.abdullah.order_service.service;

import be.abdullah.order_service.dto.OrderItemDto;
import be.abdullah.order_service.dto.OrderRequest;
import be.abdullah.order_service.model.Order;
import be.abdullah.order_service.model.OrderItem;
import be.abdullah.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;

    public void placeOrder(OrderRequest orderRequest){
        Order order = new Order();
        order.setOrderNumber(UUID.randomUUID().toString());

        List<OrderItem> orderItems = orderRequest.getOrderItems().stream()
                .map(this::toEntity)
                .toList();

        order.setOrderItems(orderItems);

        orderItems.forEach(orderItem -> {
            orderItem.setOrder(order);
        });

        orderRepository.save(order);
    }

    private OrderItem toEntity(OrderItemDto orderItemDto) {
        return OrderItem.builder()
                .quantity(orderItemDto.getQuantity())
                .price(orderItemDto.getPrice())
                .skuCode(orderItemDto.getSkuCode())
                .build();
    }
}
