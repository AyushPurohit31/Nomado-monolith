package com.ayush.nomado.service;

import com.ayush.nomado.dto.PaymentRequestDTO;
import com.ayush.nomado.dto.PaymentResponseDTO;
import com.ayush.nomado.dto.BookingResponseDTO;
import com.ayush.nomado.entity.Payment;
import com.ayush.nomado.entity.Booking;
import com.ayush.nomado.repository.PaymentRepository;
import com.ayush.nomado.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements IPaymentService {
    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    public PaymentResponseDTO createPayment(PaymentRequestDTO dto) {
        Payment payment = toPayment(dto);
        Payment saved = paymentRepository.save(payment);
        return toPaymentResponseDTO(saved);
    }

    public Optional<PaymentResponseDTO> getPaymentById(Long id) {
        return paymentRepository.findById(id).map(this::toPaymentResponseDTO);
    }

    public List<PaymentResponseDTO> getAllPayments() {
        return paymentRepository.findAll().stream().map(this::toPaymentResponseDTO).collect(Collectors.toList());
    }

    public PaymentResponseDTO updatePayment(Long id, PaymentRequestDTO dto) {
        Optional<Payment> paymentOpt = paymentRepository.findById(id);
        if (paymentOpt.isPresent()) {
            Payment payment = paymentOpt.get();
            payment.setAmount(dto.amount);
            payment.setStatus(dto.status);
            Payment updated = paymentRepository.save(payment);
            return toPaymentResponseDTO(updated);
        }
        return null;
    }

    public boolean deletePayment(Long id) {
        if (paymentRepository.existsById(id)) {
            paymentRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private Payment toPayment(PaymentRequestDTO dto) {
        Booking booking = bookingRepository.findById(dto.bookingId).orElse(null);
        return Payment.builder()
                .booking(booking)
                .amount(dto.amount)
                .status(dto.status)
                .paymentDate(java.time.LocalDateTime.now())
                .build();
    }

    private PaymentResponseDTO toPaymentResponseDTO(Payment payment) {
        PaymentResponseDTO dto = new PaymentResponseDTO();
        dto.paymentId = payment.getPaymentId();
        dto.amount = payment.getAmount();
        dto.status = payment.getStatus();
        dto.paymentDate = payment.getPaymentDate();
        if (payment.getBooking() != null) {
            BookingResponseDTO bookingDto = new BookingResponseDTO();
            bookingDto.bookingId = payment.getBooking().getBookingId();
            bookingDto.startTime = payment.getBooking().getStartTime();
            bookingDto.endTime = payment.getBooking().getEndTime();
            bookingDto.totalPrice = payment.getBooking().getTotalPrice();
            bookingDto.status = payment.getBooking().getStatus();
            bookingDto.user = null;
            bookingDto.vehicle = null;
            bookingDto.payment = null;
            dto.booking = bookingDto;
        }
        return dto;
    }
}
