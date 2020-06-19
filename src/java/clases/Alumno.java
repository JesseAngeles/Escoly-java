package clases;

public class Alumno {
    
    private int id_alu;
    private int id_pro;
    private int id_tut_1;
    private int id_tut_2;
    private int id_tut_3;
    private String nom_alu;
    private String app_alu;
    private String apm_alu;
    private boolean sal_alu;

    /*-------
    INTANCIAS
    -------*/
    
    Profesor pro = new Profesor();
    Tutor tut = new Tutor();
    
    public Alumno() {
    }

    public Alumno(int id_alu, int id_pro, int id_tut_1, int id_tut_2, int id_tut_3, String nom_alu, String app_alu, String apm_alu, boolean sal_alu) {
        this.id_alu = id_alu;
        this.id_pro = id_pro;
        this.id_tut_1 = id_tut_1;
        this.id_tut_2 = id_tut_2;
        this.id_tut_3 = id_tut_3;
        this.nom_alu = nom_alu;
        this.app_alu = app_alu;
        this.apm_alu = apm_alu;
        this.sal_alu = sal_alu;
    }

    

    
    
    /*----------------
    SETTERS && GETTERS
    ----------------*/

    public int getId_alu() {
        return id_alu;
    }

    public void setId_alu(int id_alu) {
        this.id_alu = id_alu;
    }

    public int getId_pro() {
        return id_pro;
    }

    public void setId_pro(int id_pro) {
        this.id_pro = id_pro;
    }

    public int getId_tut_1() {
        return id_tut_1;
    }

    public void setId_tut_1(int id_tut_1) {
        this.id_tut_1 = id_tut_1;
    }

    public int getId_tut_2() {
        return id_tut_2;
    }

    public void setId_tut_2(int id_tut_2) {
        this.id_tut_2 = id_tut_2;
    }

    public int getId_tut_3() {
        return id_tut_3;
    }

    public void setId_tut_3(int id_tut_3) {
        this.id_tut_3 = id_tut_3;
    }

    public String getNom_alu() {
        return nom_alu;
    }

    public void setNom_alu(String nom_alu) {
        this.nom_alu = nom_alu;
    }

    public String getApp_alu() {
        return app_alu;
    }

    public void setApp_alu(String app_alu) {
        this.app_alu = app_alu;
    }

    public String getApm_alu() {
        return apm_alu;
    }

    public void setApm_alu(String apm_alu) {
        this.apm_alu = apm_alu;
    }

    public boolean isSal_alu() {
        return sal_alu;
    }

    public void setSal_alu(boolean sal_alu) {
        this.sal_alu = sal_alu;
    }

    public Profesor getPro() {
        return pro;
    }

    public void setPro(Profesor pro) {
        this.pro = pro;
    }

    public Tutor getTut() {
        return tut;
    }

    public void setTut(Tutor tut) {
        this.tut = tut;
    }

    

    
    
    
}
