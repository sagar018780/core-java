package com.languagefundamentals.constructors;

class Test {

    int x = 10;

    {
        x = 20;
        System.out.println(x);
    }

    Test() {
        this(30);
        System.out.println(x);
    }

    Test(int x) {
        this.x = x;
        System.out.println(x);
    }

    public static void main(String[] args) {
        new Test();
    }
}