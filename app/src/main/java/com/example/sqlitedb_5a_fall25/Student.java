package com.example.sqlitedb_5a_fall25;

public class Student {

    int id, fees;
    String name;

    public Student() {
    }

    public Student(int id, int fees, String name) {
        this.id = id;
        this.fees = fees;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getFees() {
        return fees;
    }

    public void setFees(int fees) {
        this.fees = fees;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", fees=" + fees +
                ", name='" + name + '\'' +
                '}';
    }
}
