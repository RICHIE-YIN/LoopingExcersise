package com.pluralsight;

public class ForLoop {
    public static void main(String[] args) throws InterruptedException  {
//        int i = 10;

        for(int i = 10; i >= 0; i--) {
            if(i == 0) {
                System.out.println("Launch!");
            } else {
                System.out.println(i);
                Thread.sleep(1000);
            }
        }
    }
}
