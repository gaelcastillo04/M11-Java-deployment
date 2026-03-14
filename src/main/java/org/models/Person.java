package org.models;

public class Person {
    private String name;
    private int age;
    //Este seria el constructor que inicializa las variables nombre y edad
    public Person(String name, int age) {
        this.name=name;
        this.age=age;
    }
    //Este nos permite devolver el nombre de una persona
    public String getName() {
        return name;
    }
    //Nos permite modificar el nombre de una persona
    public void setName(String name) {
        this.name=name;
    }
    //Devuelve la edad de una persona
    public int getAge() {
        return age;
    }
    //Modifica la edad de una persona
    public void setAge(int age) {
        this.age=age;
    }
}
