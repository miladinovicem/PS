/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import baza.DBBroker;
import java.util.ArrayList;
import java.util.List;
import model.Autor;
import model.Knjiga;
import model.Zanr;





public class Controller {
    private DBBroker dbb;
    private List<Knjiga> listaKnjiga =new ArrayList<>();
    private List<Autor> listaAutora= new ArrayList<>();
    
    private static Controller instance;
    public static Controller getInstancce(){
        if(instance==null){
            instance= new Controller();
        }
        return instance;
    }

    private Controller() {
        dbb=new DBBroker();
        /*Autor autor1= new Autor("Ivo", "Andric", 1892, "Biografija Ive blabla");
        Autor autor2= new Autor("Danilo", "Kis", 1935, "Biografija Danila blabla");
        Autor autor3= new Autor("Mesa", "Selimovic", 1910, "Biografija Mese blabla");
        
        Knjiga knjiga1= new Knjiga("Na Drini Cuprija", autor1, "1234567890", 1945, Zanr.ROMAN);
        Knjiga knjiga2= new Knjiga("Basta, pepeo", autor2, "0789456123", 1982, Zanr.DETEKTIVSKI);
        Knjiga knjiga3= new Knjiga("Tvrdjava", autor3, "7891230456", 1970, Zanr.POEZIJA);
        
        
        listaKnjiga.add(knjiga1);
        listaKnjiga.add(knjiga2);
        listaKnjiga.add(knjiga3);
        
        listaAutora.add(autor1);
        listaAutora.add(autor2);
        listaAutora.add(autor3);*/
        
    }

    public List<Knjiga> getListaKnjiga() {
        return listaKnjiga;
    }

    public void setListaKnjiga(List<Knjiga> listaKnjiga) {
        this.listaKnjiga = listaKnjiga;
    }

    public List<Autor> getListaAutora() {
        return listaAutora;
    }

    public void setListaAutora(List<Autor> listaAutora) {
        this.listaAutora = listaAutora;
    }

    public void obrisiKnjigu(int id) {
        
        dbb.obrisiKnjigu(id);
        //listaKnjiga.remove(selektovaniRed);
    }

    public void dodajKnjigu(Knjiga novaKnjiga) {
        dbb.dodajKnjigu(novaKnjiga);
       // listaKnjiga.add(novaKnjiga);
    }

    public List<Knjiga> ucitajListuKnjigaBaze() {
       return dbb.ucitajListuKnjigaBaze();
    }

    public List<Autor> ucitajListuAutoraIzBaze() {
        return dbb.ucitajListuAutoraIzBaze();
    }

    public void azurirajKnjigu(Knjiga knjigazaizmenu) {
        dbb.azurirajKnjigu(knjigazaizmenu);
    }

   
    
}
