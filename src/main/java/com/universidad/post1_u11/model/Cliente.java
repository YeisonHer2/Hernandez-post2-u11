package com.universidad.post1_u11.model;

public class Cliente {
    private String nombre;
    private boolean activo;
    private int score;
    private double limiteCredito;

    public Cliente(String nombre, boolean activo, int score, double limiteCredito) {
        this.nombre = nombre;
        this.activo = activo;
        this.score = score;
        this.limiteCredito = limiteCredito;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isActivo() {
        return activo;
    }

    public int getScore() {
        return score;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }
    
}
