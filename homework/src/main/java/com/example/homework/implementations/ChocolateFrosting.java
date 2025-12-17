package com.example.homework.implementations;

import com.example.homework.Frosting;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class ChocolateFrosting implements Frosting {

    @Override
    public void getFrostingType() {
        System.out.println("chocolate is frosting ");
    }


}
