package org.example.springbootnew;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class Dev {    //constrcutor injection is preffered.
    private final Laptop laptop;
//    @Autowired //field injection
//    private Laptop laptop;

    public Dev(Laptop laptop) {this.laptop = laptop;} //constructor injection

//    public void setLaptop(Laptop laptop){  //setter injection
//        this.laptop = laptop;
//    }

    public void build(){
//        Laptop laptop1 = laptop;
//        laptop1.compile();
        laptop.compile();
        System.out.println("Build form dev");
    }
}
