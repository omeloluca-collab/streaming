package com.anderson.streamingusers.entity;

public enum Plano {
    BASICO(1),
    PADRAO(2),
    PREMIUM(3);

    private final int nivel;

    Plano(int nivel) {
        this.nivel = nivel;
    }

    public int getNivel() {
        return nivel;
    }

    public boolean atende(Plano planoMinimo) {
        if (planoMinimo == null) {
            return true;
        }
        return this.nivel >= planoMinimo.nivel;
    }
}
