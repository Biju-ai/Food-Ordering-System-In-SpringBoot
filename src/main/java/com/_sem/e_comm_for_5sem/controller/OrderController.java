package com._sem.e_comm_for_5sem.controller;

import com._sem.e_comm_for_5sem.dto.Request.OrderRequest;
import com._sem.e_comm_for_5sem.dto.Responce.StripeResponce;
import com._sem.e_comm_for_5sem.repo.OrderItemRepo;
import com._sem.e_comm_for_5sem.service.OrderService;
import com._sem.e_comm_for_5sem.service.StripeSession;
import com._sem.e_comm_for_5sem.util.UserApi.ApiResponce;
import com._sem.e_comm_for_5sem.util.UserApi.RequestApi;
import com.stripe.model.checkout.Session;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/user")
public class OrderController {
    public final OrderService orderService;
    public final StripeSession stripeSession;


    public OrderController(OrderService orderService, StripeSession stripeSession, OrderItemRepo orderItemRepo) {
        this.orderService = orderService;
        this.stripeSession = stripeSession;

    }


//    @PostMapping("/orders")
//    public ApiResponce<?> order(@RequestBody  OrderRequest orderRequest, Principal principal){
//        return orderService.orders(orderRequest,principal);
//    }
    @GetMapping("/payment/success")
    public String stripeSuccess(@RequestParam("session_id") String sessionId) throws Exception {
        Session session = Session.retrieve(sessionId);

        if ("complete".equalsIgnoreCase(session.getStatus())) {
            String userEmail = session.getMetadata().get("userEmail");
            String tableNumber = session.getMetadata().get("tableNumber");
            String cartItemIdsStr = session.getMetadata().get("cartItemIds");
            String addressIdStr = session.getMetadata().get("addressId");
            String paymentintentId = session.getMetadata().get("paymentintentId");

            List<Long> cartItemIds = Arrays.stream(cartItemIdsStr.split(","))
                    .map(Long::parseLong)
                    .toList();
            Long addressId = addressIdStr != null && !addressIdStr.isEmpty() ? Long.parseLong(addressIdStr) : null;

            orderService.createOrderAfterPayment(userEmail,cartItemIds, tableNumber, addressId,paymentintentId );

            return " Payment successful. Order created!";
        }

        return " Payment failed or not veroified.";
    }

    @PostMapping("/create-checkout-session")
    public StripeResponce createCheckoutSession(@RequestBody OrderRequest orderRequest,Principal principal) throws Exception {
        return stripeSession.createStripeSession(orderRequest,principal);
    }
    @PostMapping("/listOfProduct")
    public ApiResponce<?> listOfProduct() throws Exception {
        return orderService.listOfPrduct();

    }


}
