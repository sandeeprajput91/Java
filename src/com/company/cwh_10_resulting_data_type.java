package com.company;

public class cwh_10_resulting_data_type {
    public static void main(String[] args) {
       /* byte x = 5;
        int y = 6;
        short z = 8;
        int a = y + z;
        float b = 6.54f + x;
        System.out.println(b);*/
        // Increment and Decrement operations
        int i = 56;
        // int b = i++; // first b is assigned i (56) then i is increment
        int j = 67;
        int c = ++j; // first j is increment then c is assigned j (68)
        System.out.println(i++);
        System.out.println(i);
        System.out.println(++i);
        System.out.println(i);
        int y = 7;
        System.out.println( ++y*8 );
        char a = 'b';
        System.out.println(++a);
        System.out.println(++a);
    }
}
