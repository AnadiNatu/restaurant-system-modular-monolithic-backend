package com.example.demo.modules.menu.api;

import java.util.Optional;

public interface MenuApi {
    Optional<MenuView> findById(Long id);
    long countAvailable();
}