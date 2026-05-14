//classe titular
public class Titular {

    //atributos
    private String nome;
    private String cpf;
    private String fone;
   
    //construtor
    public Titular (String nome, String cpf, String fone){
        this.setNome(nome);
        this.setCpf(cpf);
        this.setFone(fone);
    }
    //Getters e Setters
    public String getNome() {
        return nome;
    }
    public String getCpf (){
        return cpf;
    } 
    public String getFone () {
       return fone;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public void setCpf(string cpf) {
        this.cpf = cpf;
    }
    public void setFone (String fone){
        this.fone = fone;
    }
    //toString
    @Override
    public String toString(){
        return "titular{"+ "nome=" + nome + '\' "+ "cpf=" + cpf + '\' " + "fone=" + fone + '\' " + "}";
    }
}
