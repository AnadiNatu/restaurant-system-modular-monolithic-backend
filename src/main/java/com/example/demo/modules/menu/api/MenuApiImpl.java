package com.example.demo.modules.menu.api;

import com.example.demo.modules.menu.domain.MenuItem;
import com.example.demo.modules.menu.domain.port.MenuItemPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MenuApiImpl implements MenuApi{
    private final MenuItemPort menuItemPort;

    @Override
    public Optional<MenuView> findById(Long id) {
        return menuItemPort.findById(id).map(this::toView);
    }

    @Override
    public long countAvailable() {
        return menuItemPort.findByIsAvailable(true).size();
    }

    private MenuView toView(MenuItem m) {
        return MenuView.builder()
                .id(m.getId())
                .name(m.getName())
                .price(m.getPrice())
                .category(m.getCategory())
                .taxCategory(m.getTaxCategory())
                .taxRate(m.getTaxRate())
                .isAvailable(m.getIsAvailable())
                .build();
    }
}