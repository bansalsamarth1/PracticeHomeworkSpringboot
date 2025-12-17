package com.example.homework.implementations;

import com.example.homework.Frosting;
import org.springframework.stereotype.Component;

@Component

public class StrawberryFrosting implements Frosting {

    @Override
    public void getFrostingType() {
        System.out.println("strawberry is frosting");
    }
}
