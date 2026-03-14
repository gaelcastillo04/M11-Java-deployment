package org.models;

public class ScholarshipStudent extends Student{

    //Es un constructor que inicializa las variables nombre, edad y grado para un estudiante becado en este caso
    public ScholarshipStudent(String name, int age, double grade) {
        super(name, age, grade);
    }

    //En este caso devuelve que el estudiante es becado
    @Override
    public String getType() {
        return "Scholarship";
    }
}
