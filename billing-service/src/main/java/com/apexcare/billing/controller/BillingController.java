package com.apexcare.billing.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.apexcare.billing.entity.Billing;
import com.apexcare.billing.repository.BillingRepository;

@RestController
@RequestMapping("/billing")
public class BillingController {

    private final BillingRepository repository;

    public BillingController(BillingRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Billing> getAllBills() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Billing getBill(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PostMapping
    public Billing createBill(@RequestBody Billing billing) {

        double total =
                billing.getConsultationFee()
                + billing.getMedicineFee()
                + billing.getTestFee();

        billing.setTotalAmount(total);

        if (billing.getPaymentStatus() == null) {
            billing.setPaymentStatus("PENDING");
        }

        return repository.save(billing);
    }

    @PutMapping("/{id}/payment")
    public Billing updatePayment(
            @PathVariable Long id,
            @RequestParam String status) {

        Billing billing = repository.findById(id).orElse(null);

        if (billing == null) {
            return null;
        }

        billing.setPaymentStatus(status);

        return repository.save(billing);
    }

    @DeleteMapping("/{id}")
    public String deleteBill(@PathVariable Long id) {

        repository.deleteById(id);

        return "Bill deleted successfully";
    }
}