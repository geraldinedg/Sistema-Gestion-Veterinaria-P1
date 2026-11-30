package Modelos;

public class Participantes {

    private int id;
    private String dueno;
    private String animal;
    private String especie;
    private String genero;
    private String raza;
    private String campana;

    public Participantes(int id, String dueno, String animal, String especie,
                        String genero, String raza, String campana) {
        this.id = id;
        this.dueno = dueno;
        this.animal = animal;
        this.especie = especie;
        this.genero = genero;
        this.raza = raza;
        this.campana = campana;
    }

    public int getId() { return id; }
    public String getDueno() { return dueno; }
    public String getAnimal() { return animal; }
    public String getEspecie() { return especie; }
    public String getGenero() { return genero; }
    public String getRaza() { return raza; }
    public String getCampana() { return campana; }

    public void setDueno(String dueno) { this.dueno = dueno; }
    public void setAnimal(String animal) { this.animal = animal; }
    public void setEspecie(String especie) { this.especie = especie; }
    public void setGenero(String genero) { this.genero = genero; }
    public void setRaza(String raza) { this.raza = raza; }
    public void setCampana(String campana) { this.campana = campana; }
}
