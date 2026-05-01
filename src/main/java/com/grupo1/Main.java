package com.grupo1;

import com.grupo1.infraestructure.DatabaseConfig;

public class Main {

    public static void main(String[] args) throws Exception {
        DatabaseConfig dbConfig = new DatabaseConfig();
        var estudianteDao = dbConfig.getEstudianteDao();
        var profesorDao = dbConfig.getProfesorDao();
        var cursoDao = dbConfig.getCursoDao();
        var aulaDao = dbConfig.getAulaDao();
        var horarioDao = dbConfig.getHorarioDao();
        var inscripcionDao = dbConfig.getInscripcionDao();

        System.out.println("Datos registrados exitosamente.");

        dbConfig.cerrar();

    }
}
