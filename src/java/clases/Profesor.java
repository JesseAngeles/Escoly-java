package clases;

public class Profesor {
    
    private int id_pro;
    private int id_usu;
    private String ccf_dir;
    private String nom_pro;
    private String app_pro;
    private String apm_pro;
    private String gru_pro;

    /*-------
    INTANCIAS
    -------*/   
    
    Usuario usu = new Usuario();
    Director dir = new Director();
    
    public Profesor() {
    }

    public Profesor(int id_pro, int id_usu, String ccf_dir, String nom_pro, String app_pro, String apm_pro, String gru_pro) {
        this.id_pro = id_pro;
        this.id_usu = usu.getId_usu();
        this.ccf_dir = dir.getCcf_dir();
        this.nom_pro = nom_pro;
        this.app_pro = app_pro;
        this.apm_pro = apm_pro;
        this.gru_pro = gru_pro;
    }
    
    /*----------------
    SETTERS && GETTERS
    ----------------*/

    public int getId_pro() {
        return id_pro;
    }

    public void setId_pro(int id_pro) {
        this.id_pro = id_pro;
    }

    public int getId_usu() {
        return id_usu;
    }

    public void setId_usu(int id_usu) {
        this.id_usu = id_usu;
    }

    public String getCcf_dir() {
        return ccf_dir;
    }

    public void setCcf_dir(String ccf_dir) {
        this.ccf_dir = ccf_dir;
    }

    public String getNom_pro() {
        return nom_pro;
    }

    public void setNom_pro(String nom_pro) {
        this.nom_pro = nom_pro;
    }

    public String getApp_pro() {
        return app_pro;
    }

    public void setApp_pro(String app_pro) {
        this.app_pro = app_pro;
    }

    public String getApm_pro() {
        return apm_pro;
    }

    public void setApm_pro(String apm_pro) {
        this.apm_pro = apm_pro;
    }

    public String getGru_pro() {
        return gru_pro;
    }

    public void setGru_pro(String gru_pro) {
        this.gru_pro = gru_pro;
    }

    public Usuario getUsu() {
        return usu;
    }

    public void setUsu(Usuario usu) {
        this.usu = usu;
    }

    public Director getDir() {
        return dir;
    }

    public void setDir(Director dir) {
        this.dir = dir;
    }

    
    
}
