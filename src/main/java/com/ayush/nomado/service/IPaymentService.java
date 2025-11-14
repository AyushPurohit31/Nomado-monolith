package com.ayush.nomado.service;

import com.ayush.nomado.dto.PaymentRequestDTO;
import com.ayush.nomado.dto.PaymentResponseDTO;
import java.util.List;
import java.util.Optional;

public interface IPaymentService {
    PaymentResponseDTO createPayment(PaymentRequestDTO dto);
    Optional<PaymentResponseDTO> getPaymentById(Long id);
    List<PaymentResponseDTO> getAllPayments();
    PaymentResponseDTO updatePayment(Long id, PaymentRequestDTO dto);
    boolean deletePayment(Long id);
}

