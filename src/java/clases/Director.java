package clases;

public class Director {
    
    private String ccf_dir;
    private int id_usu;
    private String nom_dir;
    private String app_dir;
    private String apm_dir;
    private String esc_dir;
      
    /*-------
    INTANCIAS
    -------*/   
    
    Usuario usu = new Usuario();

    public Director() {
    }
    
    public Director(String ccf_dir, int id_usu, String nom_dir, String app_dir, String apm_dir, String esc_dir) {
        this.ccf_dir = ccf_dir;
        this.id_usu = usu.getId_usu();
        this.nom_dir = nom_dir;
        this.app_dir = app_dir;
        this.apm_dir = apm_dir;
        this.esc_dir = esc_dir;
    }
     
    /*----------------
    SETTERS && GETTERS
    ----------------*/

    public String getCcf_dir() {
        return ccf_dir;
    }

    public void setCcf_dir(String ccf_dir) {
        this.ccf_dir = ccf_dir;
    }

    public int getId_usu() {
        return id_usu;
    }

    public void setId_usu(int id_usu) {
        this.id_usu = id_usu;
    }

    public String getNom_dir() {
        return nom_dir;
    }

    public void setNom_dir(String nom_dir) {
        this.nom_dir = nom_dir;
    }

    public String getApp_dir() {
        return app_dir;
    }

    public void setApp_dir(String app_dir) {
        this.app_dir = app_dir;
    }

    public String getApm_dir() {
        return apm_dir;
    }

    public void setApm_dir(String apm_dir) {
        this.apm_dir = apm_dir;
    }

    public String getEsc_dir() {
        return esc_dir;
    }

    public void setEsc_dir(String esc_dir) {
        this.esc_dir = esc_dir;
    }

    public Usuario getUsu() {
        return usu;
    }

    public void setUsu(Usuario usu) {
        this.usu = usu;
    }
    
    
}
