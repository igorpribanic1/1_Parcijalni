import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class EvidencijaVozila {
    public static void main(String[] args) {
        String korisnickiOdabirOpcije;
        ArrayList<Vozilo> vozila = new ArrayList<>();

        try{

            System.out.println("Program za Evidenciju Vozila");

            korisnickiOdabirOpcije = odabirOpcije();

            while(!korisnickiOdabirOpcije.equals("5")) {
                switch (korisnickiOdabirOpcije) {
                    case "1":
                        try {
                            Automobil noviAutomobil = ucitajPodatkeAutomobila();
                            if(noviAutomobil != null) vozila.add(noviAutomobil);
                        } catch(NeispravniPodaciException e){
                            System.err.println(e.getMessage());
                        }
                        break;
                    case "2":
                        try {
                            Motocikl noviMotocikl = ucitajPodatkeMotocikla();
                            if(noviMotocikl != null) vozila.add(noviMotocikl);
                        } catch(NeispravniPodaciException e){
                            System.err.println(e.getMessage());
                        }
                        break;
                    case "3":
                        spremiPodatkeUDatoteku("Ispis podataka vozila.txt", vozila);
                        break;
                    case "4":
                        vozila.addAll(ucitajPodatkeIzDatoteke("Ulazni podaci.txt"));
                        break;
                }

                korisnickiOdabirOpcije = odabirOpcije();
            }

            vozila.clear();

        } catch (Exception e) {
            System.err.println(e.getMessage());
        } finally {
            vozila.clear();
        }
    }



    public static void spremiPodatkeUDatoteku(String putanjaDatoteke, ArrayList<Vozilo> vozila) throws IOException {
        File izlazniPodaci = new File(putanjaDatoteke);
        izlazniPodaci.createNewFile();

        try(FileWriter fw = new FileWriter(putanjaDatoteke);) {
            for (int i = 0; i < vozila.size(); i++) {
                String zapis = vozila.get(i).prikaziPodatake();
                fw.write(zapis + "\n");
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }




    public static ArrayList<Vozilo> ucitajPodatkeIzDatoteke(String putanjaDatoteke) throws IOException, NeispravniPodaciException {
        File ulazniPodaci = new File(putanjaDatoteke);
        Scanner sc = new Scanner(ulazniPodaci);
        ArrayList<Vozilo> vozila = new ArrayList<>();

        while (sc.hasNextLine()) {
            String zapis = sc.nextLine();
            String[] podaci = zapis.split(", ");
            if (podaci[0].equals("Automobil")) {
                Automobil automobil = new Automobil(podaci[1], podaci[2], podaci[3], podaci[4]);
                vozila.add(automobil);
            } else if (podaci[0].equals("Motocikl")) {
                Motocikl motocikl = new Motocikl(podaci[1], podaci[2], podaci[3], podaci[4]);
                vozila.add(motocikl);
            }
        }

        return vozila;
    }



    public static String odabirOpcije() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String korisnickiUnos;
        boolean validInput = false;
        ArrayList<String> opcije = new ArrayList<>();

        opcije.add("1");
        opcije.add("2");
        opcije.add("3");
        opcije.add("4");
        opcije.add("5");

        System.out.print("Odaberite jednu od opcija (1-Automobil, 2-Motor, 3-Ispis podataka u datoteku, 4-Učitavanje podataka iz datoteke, 5-Kraj unosa): ");
        korisnickiUnos = br.readLine();
        if(opcije.contains(korisnickiUnos)) validInput = true;

        while(!validInput){
            System.out.print("Neispravan odabir opcije! Odaberite jednu od opcija (1-Automobil, 2-Motor, 3-Ispis podataka u datoteku, 4-Učitavanje podataka iz datoteke, 5-Kraj unosa): ");
            korisnickiUnos = br.readLine();
            if(opcije.contains(korisnickiUnos)) validInput = true;
        }

        return korisnickiUnos;
    }




    public static Automobil ucitajPodatkeAutomobila() throws NeispravniPodaciException, IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String registarskiBroj;
        String marka;
        String godinaProizvodnje;
        String brojVrata;

        System.out.print("Upišite registarski broj: ");
        registarskiBroj = br.readLine();
        System.out.print("Upišite marku: ");
        marka = br.readLine();
        System.out.print("Upišite godinu proizvodnje: ");
        godinaProizvodnje = br.readLine();
        System.out.print("Upišite broj vrata: ");
        brojVrata = br.readLine();

        try {
            if (Integer.parseInt(godinaProizvodnje) < 0) {
                throw new NeispravniPodaciException("Godina proizvodnje ne smije biti negativan broj");
            }
        } catch(NumberFormatException e){
            System.err.println("Godina proizvodnje mora biti cijeli broj. ");
            return null;
        }

        try {
            if(Integer.parseInt(brojVrata) < 0){
                throw new NeispravniPodaciException("Broj vrata ne smije biti negativan broj");
            }
        } catch(NumberFormatException e){
            System.err.println("Broj vrata mora biti cijeli broj. ");
            return null;
        }

        Automobil automobil = new Automobil(registarskiBroj, marka, godinaProizvodnje, brojVrata);

        return automobil;
    }




    public static Motocikl ucitajPodatkeMotocikla() throws NeispravniPodaciException, IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String registarskiBroj;
        String marka;
        String godinaProizvodnje;
        String tipMotora;

        System.out.print("Upišite registarski broj: ");
        registarskiBroj = br.readLine();
        System.out.print("Upišite marku: ");
        marka = br.readLine();
        System.out.print("Upišite godinu proizvodnje: ");
        godinaProizvodnje = br.readLine();
        System.out.print("Upišite tip motora: ");
        tipMotora = br.readLine();

        try {
            if (Integer.parseInt(godinaProizvodnje) < 0) {
                throw new NeispravniPodaciException("Godina proizvodnje ne smije biti negativan broj");
            }
        } catch(NumberFormatException e){
            System.err.println("Godina proizvodnje mora biti cijeli broj. ");
            return null;
        }

        Motocikl motocikl = new Motocikl(registarskiBroj, marka, godinaProizvodnje, tipMotora);

        return motocikl;
    }
}
