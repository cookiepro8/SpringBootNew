package org.example.springbootnew;

import org.springframework.stereotype.Component;

@Component //creates an object in IoC container
public class Laptop implements Computer { //class
    public void compile(){ //object
        System.out.println("Compiling the code...");
    }

}
