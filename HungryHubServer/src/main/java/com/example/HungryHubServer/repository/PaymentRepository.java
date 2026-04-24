package com.example.HungryHubServer.repository;

import com.example.HungryHubServer.model.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends MongoRepository<Payment, String> {
    Optional<Payment> findByOrderId(String orderId);
    List<Payment> findByUserId(String userId);
    Optional<Payment> findByTransactionId(String transactionId);
    List<Payment> findByStatus(String status);
    List<Payment> findByUserIdOrderByCreatedAtDesc(String userId);
}
