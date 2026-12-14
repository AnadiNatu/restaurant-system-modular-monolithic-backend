package com.example.demo.modules.customer.api;

import com.example.demo.modules.customer.domain.Customer;
import com.example.demo.modules.customer.domain.port.CustomerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerApiImpl implements CustomerApi{
    private final CustomerPort customerPort;

    @Override
    @Transactional(readOnly = true)
    public Optional<CustomerView> findById(Long id) {
        return customerPort.findById(id).map(this::toView);
    }

    @Override
    @Transactional
    public void recordVisit(Long id) {
        customerPort.findById(id).ifPresent(c -> {
            c.setTotalVisits((c.getTotalVisits() == null ? 0 : c.getTotalVisits()) + 1);
            customerPort.save(c);
        });
    }

    @Override
    @Transactional(readOnly = true)
    public long countAll() {
        return customerPort.findAll().size();
    }

    private CustomerView toView(Customer c) {
        return CustomerView.builder()
                .id(c.getId())
                .name(c.getName())
                .email(c.getEmail())
                .phone(c.getPhone())
                .customerType(c.getCustomerType() != null ? c.getCustomerType().name() : null)
                .gstNumber(c.getGstNumber())
                .build();
    }

}