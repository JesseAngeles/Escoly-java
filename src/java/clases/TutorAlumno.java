package clases;

public class TutorAlumno {
    
    private int id_tut;
    private int id_alu;

    public TutorAlumno() {
    }

    public TutorAlumno(int id_tut, int id_alu) {
        this.id_tut = id_tut;
        this.id_alu = id_alu;
    }

    public int getId_tut() {
        return id_tut;
    }

    public void setId_tut(int id_tut) {
        this.id_tut = id_tut;
    }

    public int getId_alu() {
        return id_alu;
    }

    public void setId_alu(int id_alu) {
        this.id_alu = id_alu;
    }
    
    
    
}
