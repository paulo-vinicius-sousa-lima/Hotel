package ucb.hotel.view;

import ucb.hotel.model.Camareiro;
import ucb.hotel.model.Gerente;
import ucb.hotel.model.Recepcionista;

/**
 *
 * @author paulo.vlima
 */
public class Hotel {

    public static void main(String[] args) {
        
        Camareiro camareiro = new Camareiro();
        Gerente gerente = new Gerente();
        Recepcionista recepcionista = new Recepcionista();
        
        camareiro.limparQuaro(1);
        camareiro.reporSuprimentos(1);
        
        gerente.admistra("0798689667");
        gerente.demiti("0798689667");
        
        recepcionista.fazerCheckIn("070927408920");
        recepcionista.fazerCheckOut("57867676686");
        
    }
}
