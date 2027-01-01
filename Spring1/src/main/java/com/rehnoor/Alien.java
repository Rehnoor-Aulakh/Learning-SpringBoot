package com.rehnoor;

public class Alien {
    private int age;
    private Computer com;
    private int salary;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        System.out.println("Setting age to "+age);
        this.age = age;
    }

    public Alien() {
        System.out.println("Default constructor called");
    }

    public Alien(int age) {
        System.out.println("Parameterized constructor called");
        this.age = age;
    }

//    public Alien(int age, Laptop laptop, int salary) {
//        System.out.println("Parameterized constructor with Laptop called");
//        this.age = age;
//        this.laptop = laptop;
//        this.salary = salary;
//    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public Computer getCom() {
        return com;
    }

    public void setCom(Computer com) {
        this.com = com;
    }

    public void code() {
        System.out.println("Coding");
        com.compile();
    }
}
