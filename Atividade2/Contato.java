package Atividade2;

class Contato {
    private String nome;
    private String telefone;

      public String getTelefone(){
        return this.telefone;
    }
       public String getNome(){
        return this.nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setTelefone(String telefone){
        if(telefone.length() == 8){
             this.telefone = telefone;
        } else{
            System.out.println("Número de telefone inválido. O número deve conter 8 dígitos.");
        }
    }
 }
