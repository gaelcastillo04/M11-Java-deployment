package org.models;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class StudentSystem {
    private final Scanner sc;
    private final ArrayList<String> studentNames;
    private final ArrayList<Student> students;
    private final HashMap<String, Double> studentGradesMap;

    //Es un constructor que inicializa scanner, listas y mapa del sistema
    public StudentSystem() {
        sc=new Scanner(System.in);
        studentNames=new ArrayList<>();
        students=new ArrayList<>();
        studentGradesMap=new HashMap<>();
    }
    //Este metodo inicia el sistema y mantiene el menu activo hasta que el usario eliga la opcion de salir (5)
    public void start() {
        int option = 0;
        while (option != 5) {
            //despliega nuestra menu
            showMenu();
            option=readInt("Porfavor, elige una opción: ");
            switch (option) {
                case 1:
                    registerStudent();
                    break;
                case 2:
                    viewGrades();
                    break;
                case 3:
                    viewStatistics();
                    break;
                case 4:
                    searchStudent();
                    break;
                case 5:
                    System.out.println("Saliendo del sistema, Muchas gracias :)");
                    break;
                default:
                    System.out.println("Esta no es una opción inválida. Porfavor, intente de nuevo.");
            }
        }
        sc.close();
    }

    //Este metodo desplega el menu principal
    public void showMenu() {
        System.out.println();
        System.out.println("STUDENT SYSTEM v1.0");
        System.out.println("-------------------");
        System.out.println("1. Register students");
        System.out.println("2. View grades");
        System.out.println("3. View statistics");
        System.out.println("4. Search student");
        System.out.println("5. Exit");
    }

    //Registra un estudiante nuevo con la validacion de sus datos
    public void registerStudent() {
        System.out.print("Ingrese el nombre del estudiante: ");
        String name=sc.nextLine();
        int age=readInt("Ingrese la edad del estudiante: ");
        double grade;
        do{
            grade = readDouble("Ingrese la calificacion del estudiante (del 0.0 al 10.0): ");
            //en caso de que la calificacion no este en este rango lanza un mensaje de error
            if (grade < 0.0 || grade > 10.0) {
                System.out.println("Calificación inválida. La calificacion debe estar entre 0.0 y 10.0.");
            }
        } while (grade < 0.0 || grade > 10.0);

        int typeOption = readInt("Ingresa el tipo de estudiante (1 = Regular, 2 = Scholarship): ");
        //dependiendo de la opcion elegida se inicializa el tipo de estudiante
        Student student;
        if (typeOption==2) {
            student=new ScholarshipStudent(name, age, grade);
        } else {
            student=new RegularStudent(name, age, grade);
        }

        studentNames.add(name);
        students.add(student);
        studentGradesMap.put(name, grade);
        System.out.println("El estudiante fue registrado correctamente.");
    }

    //Este metodo muestra la lista de los estudiantes mediante un ciclo for
    public void viewGrades() {
        if (students.isEmpty()) {
            System.out.println("Por el momento no hay estudiantes registrados");
            return;
        }

        System.out.println("\n---Lista de estudiantes---");
        for (int i=0; i<students.size(); i++) {
            System.out.print((i + 1) + ". ");
            students.get(i).displayInfo(true);
            System.out.println("Tipo: " + students.get(i).getType());
        }
    }

    //Este metodo muestras las estadisticas de un grupo
    public void viewStatistics() {
        if (students.isEmpty()) {
            System.out.println("Por el momento no hay estudiantes registrados");
            return;
        }

        double[] grades = getGradesArray();

        System.out.println("\n---Estadisticas---");
        System.out.println("Promedio del grupo: " + calculateAverage(grades));
        System.out.println("Calificacion más alta: " + highestGrade(grades));
        System.out.println("Calificaciin más baja: " + lowestGrade(grades));
        System.out.println("Cantidad de aprobados: " + countPassed(grades));
        System.out.println("Cantidad de reprobados: " + (grades.length - countPassed(grades)));
    }

    //Este metodo se encarga de buscar un estudiante por su nombre en el HashMap y luego muestra el resultado
    public void searchStudent() {
        //en caso de que no haya ningun estudiante
        if (studentGradesMap.isEmpty()) {
            System.out.println("Por el momento no hay estudiantes registrados");
            return;
        }

        System.out.print("Ingresa el nombre del estudiante a buscar: ");
        String searchName=sc.nextLine();

        if (studentGradesMap.containsKey(searchName)) {
            double foundGrade=studentGradesMap.get(searchName);
            System.out.println("Estudiante encontrado: "+searchName);
            System.out.println("Calificacion: "+foundGrade);
            System.out.println("Estatus: "+getStatus(foundGrade));
        } else {
            System.out.println("El estudiante no fue encontrado");
        }
    }

    //Este metodo convierte la lista de estudiantes en un arreglo de calificaciones
    public double[] getGradesArray() {
        double[] grades=new double[students.size()];
        for (int i =0;i<students.size();i++) {
            grades[i]=students.get(i).getGrade();
        }
        return grades;
    }

    //Este metodo calcula el promedio del grupo usando internamente el metodo recursivo llamado sumGrades
    public double calculateAverage(double[] grades) {
        if (grades==null || grades.length==0) {
            return 0.0;
        }
        return sumGrades(grades, 0) / grades.length;
    }

    //Este metodo devueleve el estatus segun la calificacion recibida
    public String getStatus(double grade) {
        if (grade>=6.0) {
            return "Passed";
        } else {
            return "Failed";
        }
    }

    //Este metodo devuelve la califiacion mas alta del arreglo
    public double highestGrade(double[] grades) {
        if (grades==null || grades.length==0) {
            return 0.0;
        }

        double highest=grades[0];
        for (int i =1;i<grades.length;i++) {
            if (grades[i] >highest) {
                highest=grades[i];
            }
        }
        return highest;
    }

    //Este metodo es basicamente lo mismo pero devuelve la calificacion mas baja del arreglo
    public double lowestGrade(double[] grades) {
        if (grades == null || grades.length == 0) {
            return 0.0;
        }

        double lowest = grades[0];
        for (int i=1; i<grades.length;i++) {
            if (grades[i]<lowest) {
                lowest=grades[i];
            }
        }
        return lowest;
    }

    //Este metodo cuenta cuantos estudiantes aprobaron (es decir estudiantes con calificacion mayor o igual a 6.0)
    public int countPassed(double[] grades) {
        int count=0;
        for (int i= 0; i<grades.length;i++) {
            if (grades[i]>=6.0) {
                count++;
            }
        }
        return count;
    }

    //Suma las calificacion de forma recursiva, comenzando desde el indice que recibe
    public double sumGrades(double[] grades, int i) {
        if (i>=grades.length) {
            return 0.0;
        }
        return grades[i]+sumGrades(grades, i + 1);
    }

    //Este metodo lee un numero entero en la consola y valida que la entrada sea correcta, si es invalida, se vuelve a repetir el metodo
    public int readInt(String message) {
        while (true) {
            System.out.print(message);
            if (sc.hasNextInt()) {
                int value=sc.nextInt();
                sc.nextLine();
                return value;
            } else {
                System.out.println("Entrada invalida. Porfavor ingresa un numero entero.");
                sc.nextLine();
            }
        }
    }

    //Este metodo lee un numero decimal en la consola y valida que la entrada sea correcta, si es invalida, se vuelve a repetir el metodo
    public double readDouble(String message) {
        while (true) {
            System.out.print(message);
            if (sc.hasNextDouble()) {
                double value = sc.nextDouble();
                sc.nextLine();
                return value;
            } else {
                System.out.println("Entrada invalida. Porfavor ingresa un numero decimal.");
                sc.nextLine();
            }
        }
    }
}
