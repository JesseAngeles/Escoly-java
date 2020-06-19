package clases;

public class Tutor {
    
    private int id_tut;
    private int id_usu;
    private String nom_tut;
    private String app_tut;
    private String apm_tut;
    
    /*-------
    INTANCIAS
    -------*/ 

    
    public Tutor() {
    }

    public Tutor(int id_tut, int id_usu, String nom_tut, String app_tut, String apm_tut) {
        this.id_tut = id_tut;
        this.id_usu = id_usu;
        this.nom_tut = nom_tut;
        this.app_tut = app_tut;
        this.apm_tut = apm_tut;
    }
          
    /*----------------
    SETTERS && GETTERS
    ----------------*/

    public int getId_tut() {
        return id_tut;
    }

    public void setId_tut(int id_tut) {
        this.id_tut = id_tut;
    }

    public int getId_usu() {
        return id_usu;
    }

    public void setId_usu(int id_usu) {
        this.id_usu = id_usu;
    }

    public String getNom_tut() {
        return nom_tut;
    }

    public void setNom_tut(String nom_tut) {
        this.nom_tut = nom_tut;
    }

    public String getApp_tut() {
        return app_tut;
    }

    public void setApp_tut(String app_tut) {
        this.app_tut = app_tut;
    }

    public String getApm_tut() {
        return apm_tut;
    }

    public void setApm_tut(String apm_tut) {
        this.apm_tut = apm_tut;
    }

    

    
}
