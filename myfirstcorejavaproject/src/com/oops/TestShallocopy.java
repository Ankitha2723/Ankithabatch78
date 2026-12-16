
package com.oops;

class Employee implements Cloneable {

    int id;
    String name;
    Address address;

    public Employee(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    @Override
    public Employee clone() throws CloneNotSupportedException {
        return (Employee) super.clone();
    }
}

class Address {
    String city;

    public Address(String city) {
        this.city = city;
    }
}

public class TestShallocopy {

    public static void main(String[] args) throws CloneNotSupportedException {

        Address add = new Address("hyderabad");

        Employee e1 = new Employee(1, "ankitha", add);

        System.out.println(e1.name);
        System.out.println(e1.id);
        System.out.println(e1.address.city);

        // Creating shallow copy
        Employee emp = e1.clone();

        System.out.println(emp.name);
        System.out.println(emp.id);
        System.out.println(emp.address.city);

        System.out.println("************************");

        emp.id = 2;
        emp.name = "Anki";
        emp.address.city = "chennai";

        System.out.println(emp.name);
        System.out.println(emp.id);
        System.out.println(emp.address.city);

        System.out.println("************************");

        System.out.println(e1.name);
        System.out.println(e1.id);
        System.out.println(e1.address.city);
    }
}
