package org.models;

public class Student extends Person{
    private double grade;

    //Este es un constructor que incializa el nombre, edad y calificacion
    public Student(String name, int age, double grade) {
        super(name,age);
        this.grade=grade;
    }
    //Esto nos devuelve la calificacion del estudiante
    public double getGrade() {
        return grade;
    }
    //Modifica la calificacion de un estudiante
    public void setGrade(double grade) {
        this.grade=grade;
    }
    //Nos devuelve el estado de un estudiante dependiendo de su calificacion
    public String getStatus() {
        if (grade >=6.0) {
            return "Passed";
        } else {
            return "Failed";
        }
    }
    //Simplemente devuelve el tipo de estudiante
    public String getType() {
        return "Student";
    }
    //Nos muestra la informacion del estudiante
    public void displayInfo() {
        System.out.println("Nombre: "+getName()+" | Edad: "+getAge()+" | Calificación: "+grade);
    }
    //Nos muestra la informacion del estudiante y aparte el estatus
    public void displayInfo(boolean showStatus) {
        if (showStatus) {
            System.out.println("Nombre: " +getName()+ " | Edad: "+getAge()+" | Calificación: "+grade+" | Estatus: "+getStatus());
        } else {
            displayInfo();
        }
    }
}

