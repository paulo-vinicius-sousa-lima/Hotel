package ucb.hotel.model;

/**
 *
 * @author paulo.vlima
 */
public class Gerente {
    
    public void admistra(String cpf){
        System.out.println("Administrando funcionario com CPF: " + cpf);
    }
    
    public void demiti(String cpf){
        System.out.println("Demitindo funcionario com CPF: " + cpf);
    }
    
}
