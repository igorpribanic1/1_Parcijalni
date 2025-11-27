import java.io.IOException;

public class Motocikl extends Vozilo {
    private String tipMotora;

    public Motocikl(String registarskiBroj, String marka, String godinaProizvodnje, String tipMotora){
        super(registarskiBroj, marka, godinaProizvodnje);
        this.tipMotora = tipMotora;
    }

    public String getTipMotora() {
        return tipMotora;
    }

    public void setTipMotora(String tipMotora) {
        this.tipMotora = tipMotora;
    }

    public String prikaziPodatake(){
        return "Motocikl, " + super.prikaziPodatake() + ", " + tipMotora;
    }

}
