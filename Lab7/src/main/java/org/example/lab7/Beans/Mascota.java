package org.example.lab7.Beans;

public class Mascota {
    private int mascotaId;
    private String mascotaNombre;
    private int mascotaEdad;
    private float mascotaPeso;

    private Especie especie;
    private Veterinario veterinario;
    private Dueno dueno;

    public int getMascotaId() {
        return mascotaId;
    }

    public void setMascotaId(int mascotaId) {
        this.mascotaId = mascotaId;
    }

    public String getMascotaNombre() {
        return mascotaNombre;
    }

    public void setMascotaNombre(String mascotaNombre) {
        this.mascotaNombre = mascotaNombre;
    }

    public int getMascotaEdad() {
        return mascotaEdad;
    }

    public void setMascotaEdad(int mascotaEdad) {
        this.mascotaEdad = mascotaEdad;
    }

    public float getMascotaPeso() {
        return mascotaPeso;
    }

    public void setMascotaPeso(float mascotaPeso) {
        this.mascotaPeso = mascotaPeso;
    }

    public Especie getEspecie() {
        return especie;
    }

    public void setEspecie(Especie especie) {
        this.especie = especie;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(Veterinario veterinario) {
        this.veterinario = veterinario;
    }

    public Dueno getDueno() {
        return dueno;
    }

    public void setDueno(Dueno dueno) {
        this.dueno = dueno;
    }
}
