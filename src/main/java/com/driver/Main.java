
package com.driver;

public class Main {

    public static void main(String[] args) {

        // Creating object of RWOnly
        RWOnly obj = new RWOnly();

        // Directly accessing private variable (Not allowed)

        // obj.name = "Tushar";
        // Error: name has private access in RWOnly

        // System.out.println(obj.name);
        // Error: name has private access in RWOnly

        // Setting value using setter
        obj.setName("Tushar");

        // Accessing value using getter
        System.out.println(obj.getName());
    }
}
