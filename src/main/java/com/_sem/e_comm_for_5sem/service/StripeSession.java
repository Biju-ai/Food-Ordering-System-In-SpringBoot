package com._sem.e_comm_for_5sem.service;

import com._sem.e_comm_for_5sem.dto.Request.OrderRequest;
import com._sem.e_comm_for_5sem.dto.Responce.StripeResponce;
import com._sem.e_comm_for_5sem.entity.Cart;
import com._sem.e_comm_for_5sem.entity.CartItem;
import com._sem.e_comm_for_5sem.entity.UserLogin;
import com._sem.e_comm_for_5sem.repo.CartItemRespository;
import com._sem.e_comm_for_5sem.repo.CartRepository;
import com._sem.e_comm_for_5sem.repo.UserRepository;
import com._sem.e_comm_for_5sem.util.UserApi.RequestApi;
import com.stripe.Stripe;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

@Service
public class StripeSession {
    private final UserRepository userRepository;
    private final CartItemRespository cartItemRespository;
    private final CartRepository cartRepository;

    @Value("${spring.datasource.stripe.secretKey}")
    private String stripSecretKey;

    public StripeSession(UserRepository userRepository, CartItemRespository cartItemRespository, CartRepository cartRepository) {
        this.userRepository = userRepository;
        this.cartItemRespository = cartItemRespository;
        this.cartRepository = cartRepository;
    }



    public StripeResponce createStripeSession(OrderRequest orderRequest, Principal principal) throws Exception {

        UserLogin user = userRepository.findByEmail(principal.getName());
        if (user == null) throw new RuntimeException("User not found");

        Cart cart = cartRepository.findByUserLogin(user);
        if (cart == null) throw new RuntimeException("Cart not found");

        List<CartItem> cartItemList = cartItemRespository.findByCart(cart);
        List<CartItem> selectedItems = cartItemList.stream()
                .filter(item -> orderRequest.getOrderid().contains(item.getProduct().getProductid()))
                .toList();

        if (selectedItems.isEmpty()) throw new RuntimeException("No selected products");



        Stripe.apiKey = stripSecretKey; // inject via @Value

        List<SessionCreateParams.LineItem> lineItems = new ArrayList<>();
        for (CartItem item : selectedItems) {
            lineItems.add(SessionCreateParams.LineItem.builder()
                    .setQuantity((long) item.getQuantity())
                    .setPriceData(
                            SessionCreateParams.LineItem.PriceData.builder()
                                    .setCurrency("npr")
                                    .setUnitAmount((long) (item.getProduct().getProductprice() * 100)) // cents
                                    .setProductData(
                                            SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                                    .setName(item.getProduct().getProductname())
                                                    .build()
                                    )
                                    .build()
                    )
                    .build()
            );
        }

        SessionCreateParams params = SessionCreateParams.builder()
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("http://localhost:5173/payment/success?session_id={CHECKOUT_SESSION_ID}")
                .setCancelUrl("http://localhost:5173/payment/cancel")
                .addAllLineItem(lineItems)
                .putMetadata("userEmail", user.getEmail())
                .putMetadata("tableNumber", orderRequest.getTabelNumber())
                .putMetadata("cartItemIds", selectedItems.stream()
                        .map(i -> i.getId().toString())
                        .reduce((a,b)->a+","+b)
                        .orElse(""))
                .putMetadata("addressId", orderRequest.getAddresid() != null ? orderRequest.getAddresid().toString() : "")
                .build();

        Session session = Session.create(params);

        return StripeResponce.builder()
                .status("success")
                .message("Stripe session created")
                .sessionId(session.getId())
                .sessionUrl(session.getUrl())
                .build();
    }

}
