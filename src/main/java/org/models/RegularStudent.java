package org.models;

public class RegularStudent extends Student {
    //Es un constructor que inicializa las variables nombre, edad y grado para un estudiante regular
    public RegularStudent(String name, int age, double grade) {
        super(name, age, grade);
    }
    //Esto devuelve que el estudiante es un estudiante Regular
    @Override
    public String getType() {
        return "Regular";
    }
}
