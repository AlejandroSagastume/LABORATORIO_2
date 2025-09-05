public class Ficha {
    private String simbolo;
    private boolean visible;
    private boolean emparejada;

    public Ficha(String simbolo) {
        this.simbolo = simbolo;
        this.visible = false;
        this.emparejada = false;
    }

    public void mostrar() {
        if (!emparejada) {
            this.visible = true;
        }
    }

    public void ocultar() {
        if (!emparejada) {
            this.visible = false;
        }
    }

    public void emparejar() {
        this.emparejada = true;
        this.visible = true;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isEmparejada() {
        return emparejada;
    }
}