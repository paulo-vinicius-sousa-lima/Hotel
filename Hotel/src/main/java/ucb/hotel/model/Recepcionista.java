package ucb.hotel.model;

/**
 *
 * @author paulo.vlima
 */
public class Recepcionista {
    
    public void fazerCheckIn(String cpf){
        System.out.println("Fazendo checkIn do hospede com CPF: " + cpf);
    }
    
    public void fazerCheckOut(String cpf){
        System.out.println("Fazendo checkOut do hospede com CPF: " + cpf);
    }
    
}
