import java.io.IOException;

public abstract class Vozilo {
   private String registarskiBroj;
   private String marka;
   private String godinaProizvodnje;

    public Vozilo(String registarskiBroj, String marka, String godinaProizvodnje){
        this.registarskiBroj = registarskiBroj;
        this.marka = marka;
        this.godinaProizvodnje = godinaProizvodnje;
    }

    private String getRegistarskiBroj() {
        return registarskiBroj;
    }

    private void setRegistarskiBroj(String registarskiBroj) {
        this.registarskiBroj = registarskiBroj;
    }

    private String getMarka() {
        return marka;
    }

    private void setMarka(String marka) {
        this.marka = marka;
    }

    private String getGodinaProizvodnje() {
        return godinaProizvodnje;
    }

    private void setGodinaProizvodnje(String godinaProizvodnje) {
        this.godinaProizvodnje = godinaProizvodnje;
    }

    public String prikaziPodatake(){
        return registarskiBroj + ", " + marka + ", " + godinaProizvodnje;
    }
}
