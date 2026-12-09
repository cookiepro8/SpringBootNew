package org.example.springbootnew;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dev {
    private final Computer computer;

    public Dev(Computer computer){  //constructor injection
        this.computer = computer;
    }


    public void build() {
        System.out.println("Compiling from a computer...");
        computer.compile();

    }
}
