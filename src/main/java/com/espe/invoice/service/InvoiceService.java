package com.espe.invoice.service;

import com.espe.invoice.exception.ResourceNotFoundException;
import com.espe.invoice.model.Invoice;
import com.espe.invoice.repository.InvoiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;

    public InvoiceService(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    public List<Invoice> findAll() {
        return invoiceRepository.findAll();
    }

    public Invoice findById(Long id) {
        return invoiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con id: " + id));
    }

    public Invoice create(Invoice invoice) {
        return invoiceRepository.save(invoice);
    }

    public Invoice update(Long id, Invoice invoiceDetails) {
        Invoice existing = findById(id);
        existing.setInvoiceNumber(invoiceDetails.getInvoiceNumber());
        existing.setDate(invoiceDetails.getDate());
        existing.setCustomerName(invoiceDetails.getCustomerName());
        existing.setTotalAmount(invoiceDetails.getTotalAmount());
        existing.setStatus(invoiceDetails.getStatus());
        return invoiceRepository.save(existing);
    }

    public void delete(Long id) {
        Invoice existing = findById(id);
        invoiceRepository.delete(existing);
    }
}
