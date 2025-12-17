package com.example.homework.implementations;

import com.example.homework.Syrup;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class ChocolateSyrup implements Syrup {
    @Override
    public void getSyrupType() {
        System.out.println("this is chocolate syrup");
    }
}
