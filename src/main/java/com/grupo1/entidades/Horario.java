package com.grupo1.entidades;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;
import lombok.Data;

@Data
@DatabaseTable

public class Horario {

    @DatabaseField(generatedId = true)
    private int id;

    @DatabaseField
    private String dia;

    @DatabaseField
    private String horaInicio;

    @DatabaseField
    private String horaFin;

    @DatabaseField(foreign = true, foreignAutoRefresh = true, canBeNull = false)
    private Curso curso;

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

}
