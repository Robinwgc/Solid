package singleresponsibility;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        StudentRepository repository = new StudentRepository();
        List<Student> students = repository.getAll();

        StudentCsvExporter exporter = new StudentCsvExporter();
        exporter.export(students);

        System.out.println("Proceso Completado Exitosamente");
    }
}
