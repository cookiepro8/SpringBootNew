package org.example.springbootnew;

import org.springframework.stereotype.Component;

@Component
public interface Computer {
    public default void compile(){
        System.out.println("Computer compiling...");
    }
}
