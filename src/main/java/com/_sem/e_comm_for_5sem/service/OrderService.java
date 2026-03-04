package com._sem.e_comm_for_5sem.service;

import com._sem.e_comm_for_5sem.dto.Responce.OrderItemResponce;
import com._sem.e_comm_for_5sem.entity.*;
import com._sem.e_comm_for_5sem.repo.*;
import com._sem.e_comm_for_5sem.util.Enums.PaymentMethod;
import com._sem.e_comm_for_5sem.util.Enums.PaymentStatus;
import com._sem.e_comm_for_5sem.util.Enums.Status;
import com._sem.e_comm_for_5sem.util.UserApi.ApiResponce;
import com._sem.e_comm_for_5sem.util.UserApi.RequestApi;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class OrderService {
    private final UserRepository userRepository;
    private final CartItemRespository cartItemRespository;
    private final OrderRepo orderRepo;
    private final AddressRepo addressRepo;
    private final OrderItemRepo orderItemRepo;


    public OrderService(UserRepository userRepository, CartItemRespository cartItemRespository, OrderRepo orderRepo, AddressRepo addressRepo, OrderItemRepo orderItemRepo) {
        this.userRepository = userRepository;
        this.cartItemRespository = cartItemRespository;
        this.orderRepo = orderRepo;
        this.addressRepo = addressRepo;
        this.orderItemRepo = orderItemRepo;
    }

    @Transactional
    public Orders createOrderAfterPayment(String userEmail, List<Long> cartItemIds,
                                          String tableNumber, Long addressId, String paymentintentId) {

        UserLogin user = userRepository.findByEmail(userEmail);
        if (user == null) throw new RuntimeException("User not found");


        List<Orders> existingOrders = orderRepo.findByPaymentintentId(paymentintentId);
        if (existingOrders.isEmpty()) {
            return existingOrders.get(0);
        }

        List<CartItem> selectedItems = cartItemRespository.findAllById(cartItemIds);
        if (selectedItems.isEmpty()) throw new RuntimeException("No cart items found");


        Orders order = new Orders();
        order.setUserLogin(user);
        order.setOrderdate(LocalDateTime.now());
        order.setPaymentstatus(PaymentStatus.PAID);
        order.setStatus(Status.PLACED);
        order.setPaymentmethod(PaymentMethod.STRIPE);
        order.setPaymentintentId(paymentintentId);

        if (addressId != null) {
            Address address = addressRepo.findById(addressId).orElse(null);
            order.setAddress(address);
            order.setPhoneNumber(address.getPhonenumber());
            order.setTableNumber(address.getTablenumber());
        }

        double totalAmount = 0;
        for (CartItem cartItem : selectedItems) {
            OrdersItems item = new OrdersItems();
            item.setOrders(order);
            item.setProducts(cartItem.getProduct());
            item.setQuantity(cartItem.getQuantity());
            item.setPrice(cartItem.getTotalprice());
            item.setProductName(cartItem.getProductname());
            item.setProductImage(cartItem.getProductimage());
            item.setTime(LocalDateTime.now());
            item.setPaymentStatus(order.getPaymentstatus());
            item.setStatus(order.getStatus());
            item.setPaymentMethod(order.getPaymentmethod());
            item.setTableNumber(order.getTableNumber());
            item.setPhoneNumber(order.getPhoneNumber());
            item.setEmail(user.getEmail());

            order.getOrdersItems().add(item);
            totalAmount += item.getPrice();
        }

        order.setTotalamount(totalAmount);

        orderRepo.saveAndFlush(order);

        cartItemRespository.deleteAll(selectedItems);

        return order;
    }

    public ApiResponce<?> listOfPrduct() {
        List<OrdersItems> ordersItemList = orderItemRepo.findAll();

        List<OrderItemResponce> dtoList = ordersItemList.stream()
                .map(item -> new OrderItemResponce(
                        item.getId(),
                        item.getPrice(),
                        item.getQuantity(),
                        item.getProductName(),
                        item.getProductImage(),
                        item.getTime(),
                        item.getTableNumber(),
                        item.getPaymentStatus(),
                        item.getStatus(),
                        item.getPaymentMethod(),
                        item.getEmail()
                ))
                .toList();

        return RequestApi.success(1, "success item list", dtoList);


    }


}
