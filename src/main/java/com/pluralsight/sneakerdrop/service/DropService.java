package com.pluralsight.sneakerdrop.service;


import org.springframework.stereotype.Service;

@Service
public class DropService {
    public String getStatus() {
        return "Sneaker Drops Loading";
    }
}
