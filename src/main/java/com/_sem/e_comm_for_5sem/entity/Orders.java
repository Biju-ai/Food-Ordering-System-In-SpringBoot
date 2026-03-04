package com._sem.e_comm_for_5sem.entity;

import com._sem.e_comm_for_5sem.util.Enums.PaymentMethod;
import com._sem.e_comm_for_5sem.util.Enums.PaymentStatus;
import com._sem.e_comm_for_5sem.util.Enums.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="order_id")
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @Column(name="total_amount")
    private double totalamount;

    @Column(name="order_date")
    private LocalDateTime orderdate;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentmethod;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentstatus;

    @Column(name="table_number")
    private String tableNumber;

    @Column(unique = true)
    private String paymentintentId;

    @Column(name ="phone_number")
    private String phoneNumber;

    @ManyToOne
    @JoinColumn(name="user_id")
    private UserLogin userLogin;

    @OneToMany(mappedBy = "orders", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<OrdersItems> ordersItems = new ArrayList<>();


@ManyToOne
@JoinColumn(name="address_id",referencedColumnName = "id")
private Address address;
}
