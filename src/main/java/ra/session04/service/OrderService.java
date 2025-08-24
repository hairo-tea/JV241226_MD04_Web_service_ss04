package ra.session04.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.session04.model.constant.Status;
import ra.session04.model.dto.OrderDTO;
import ra.session04.model.dto.OrderDetailDTO;
import ra.session04.model.entity.Order;
import ra.session04.model.entity.OrderDetail;
import ra.session04.model.entity.Product;
import ra.session04.model.entity.ProductCart;
import ra.session04.repository.OrderDetailRepository;
import ra.session04.repository.OrderRepository;
import ra.session04.repository.ProductCartRepository;
import ra.session04.repository.ProductRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderDetailRepository orderDetailRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductCartRepository productCartRepository;

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order findById(long id) {
        return orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order save(OrderDTO orderDTO) {
        List<ProductCart> cartItems = new ArrayList<>();
        if (orderDTO.getProductCartId() != null && !orderDTO.getProductCartId().isEmpty()) {
            cartItems = productCartRepository.findByIdIn(orderDTO.getProductCartId());

            if (cartItems.isEmpty()) {
                throw new RuntimeException("cart item not found");
            }
        }

        //tạo order
        Order order = new Order();
        order.setCustomerName(orderDTO.getCustomerName());
        order.setPhoneNumber(orderDTO.getPhoneNumber());
        order.setAddress(orderDTO.getAddress());
        order.setStatus(Status.PENDING);
        order.setCreatedDate(LocalDateTime.now());

        //lưu order để có id
        orderRepository.save(order);

        //Chuyển đổi ProductCart thành OrderDetail và tính tổng tiền
        double totalAmount = 0.0;
        List<OrderDetail> orderDetails = new ArrayList<>();

        for (ProductCart cartItem : cartItems) {
            OrderDetail orderDetail = new OrderDetail();
            orderDetail.setProduct(cartItem.getProduct());
            orderDetail.setOrder(order);
            orderDetail.setQuantity(cartItem.getQuantity());

            //tính giá hiện tại
            orderDetail.setPriceBuy(cartItem.getProduct().getPrice());

            double itemTotal = orderDetail.getPriceBuy() * orderDetail.getQuantity();
            totalAmount += itemTotal;

            orderDetails.add(orderDetail);
        }
        // Lưu order details
        orderDetailRepository.saveAll(orderDetails);
        //cập nhạt tiền cho Order
        order.setTotalAmount(totalAmount);
        orderRepository.save(order);
        return order;
    }

    public String changeStatus(Long id) {
        Order oldOrder = findById(id);
        Status currentStatus = oldOrder.getStatus();

        //kiểm tra xem có thể cập nhật hay không
        if (currentStatus == Status.CANCEL || currentStatus == Status.SUCCESS) {
            return "không thể cập nhật trạng thái thành công hoặc bị hủy";
        } else {
            if (currentStatus == Status.PENDING) {
                oldOrder.setStatus(Status.CONFIRM);
            } else if (currentStatus == Status.CONFIRM) {
                oldOrder.setStatus(Status.DELIVERING);
            } else if (currentStatus == Status.DELIVERING) {
                oldOrder.setStatus(Status.SUCCESS);
            }
            Order orderUpdate = orderRepository.save(oldOrder);
            if (orderUpdate != null) {
                return "Cập nhật thành công";
            } else {
                return "Cập nhật thất bại";
            }
        }

    }

    public String cancelOrder(Long id) {
        Order order = findById(id);
        Status currentStatus = order.getStatus();
        if (currentStatus == Status.CANCEL || currentStatus == Status.SUCCESS) {
            throw new RuntimeException("Không thể hủy đơn hàng");
        }
        order.setStatus(Status.CANCEL);
        Order orderCancel = orderRepository.save(order);
        if (orderCancel != null) {
            return "Hủy đơn hàng thành công";
        } else {
            return "Hủy đơn hàng thất bại";
        }
    }
    public String deleteOrder(Long id) {
        Order order = findById(id);
        orderRepository.delete(order);
        return "Delete order";
    }
}
