package clases;

public class Contraseña {
    
    public String generadorContraseñas(){
        int i = 10;
        String max = "QWERTYUIPASDFGHJKLZXCVBNM";
        String min = "qwertyuipasdfghjkzxcvbnm";
        String sim = "@.-_";
        String num = "23456789";
        String contraseña = "";

        int desde;
        int caracter = 0;

        for (int j = 0; j < 8; j++) {

            caracter = (int) (Math.random() * 4);
            switch (caracter) {
                case 0:
                    desde = (int) (Math.random() * max.length());
                    contraseña += max.substring(desde, desde + 1);
                    break;
                case 1:
                    desde = (int) (Math.random() * min.length());
                    contraseña += min.substring(desde, desde + 1);
                    break;
                case 2:
                    desde = (int) (Math.random() * sim.length());
                    contraseña += sim.substring(desde, desde + 1);
                    break;
                case 3:
                    desde = (int) (Math.random() * num.length());
                    contraseña += num.substring(desde, desde + 1);
                    break;
            }
        }

        return contraseña;
    }
    
}
