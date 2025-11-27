import java.io.IOException;

public class Automobil extends Vozilo {
    private String brojVrata;

    public Automobil(String registarskiBroj, String marka, String godinaProizvodnje, String brojVrata){
        super(registarskiBroj, marka, godinaProizvodnje);
        this.brojVrata = brojVrata;
    }

    public String getBrojVrata() {
        return brojVrata;
    }

    public void setBrojVrata(String brojVrata) {
        this.brojVrata = brojVrata;
    }

    public String prikaziPodatake(){
        return "Automobil, " + super.prikaziPodatake() + ", " + brojVrata;
    }
}
