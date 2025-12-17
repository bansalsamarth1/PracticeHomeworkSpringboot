package com.example.homework.implementations;

import com.example.homework.Syrup;
import org.springframework.stereotype.Component;

@Component

public class StrawberrySyrup implements Syrup {
    @Override
    public void getSyrupType() {
        System.out.println("this is strawberry syrup");
    }
}
