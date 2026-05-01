package com.grupo1.infraestructure;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.jdbc.JdbcConnectionSource;
import com.j256.ormlite.table.TableUtils;
import com.grupo1.entidades.*;
import com.j256.ormlite.support.ConnectionSource;

public class DatabaseConfig {

    private static final String DATABASE_URL = "jdbc:sqlite:bd_examen_final.db";
    private ConnectionSource connectionSource;

    private Dao<Estudiante, Integer> estudianteDao;
    private Dao<Profesor, Integer> profesorDao;
    private Dao<Curso, Integer> cursoDao;
    private Dao<Aula, Integer> aulaDao;
    private Dao<Horario, Integer> horarioDao;
    private Dao<Inscripcion, Integer> inscripcionDao;

    public DatabaseConfig() throws Exception {
        connectionSource = new JdbcConnectionSource(DATABASE_URL);
        crearTablas();
        inicializarDaos();
    }

    private void crearTablas() throws Exception {
        TableUtils.createTableIfNotExists(connectionSource, Estudiante.class);
        TableUtils.createTableIfNotExists(connectionSource, Profesor.class);
        TableUtils.createTableIfNotExists(connectionSource, Aula.class);
        TableUtils.createTableIfNotExists(connectionSource, Curso.class);
        TableUtils.createTableIfNotExists(connectionSource, Horario.class);
        TableUtils.createTableIfNotExists(connectionSource, Inscripcion.class);
    }

    private void inicializarDaos() throws Exception {
        estudianteDao = DaoManager.createDao(connectionSource, Estudiante.class);
        profesorDao = DaoManager.createDao(connectionSource, Profesor.class);
        cursoDao = DaoManager.createDao(connectionSource, Curso.class);
        aulaDao = DaoManager.createDao(connectionSource, Aula.class);
        horarioDao = DaoManager.createDao(connectionSource, Horario.class);
        inscripcionDao = DaoManager.createDao(connectionSource, Inscripcion.class);
    }

    public Dao<Estudiante, Integer> getEstudianteDao() {
        return estudianteDao;
    }

    public Dao<Profesor, Integer> getProfesorDao() {
        return profesorDao;
    }

    public Dao<Curso, Integer> getCursoDao() {
        return cursoDao;
    }

    public Dao<Aula, Integer> getAulaDao() {
        return aulaDao;
    }

    public Dao<Horario, Integer> getHorarioDao() {
        return horarioDao;
    }

    public Dao<Inscripcion, Integer> getInscripcionDao() {
        return inscripcionDao;
    }

    public void cerrar() throws Exception {
        if (connectionSource != null) {
            connectionSource.close();
        }
    }

}
