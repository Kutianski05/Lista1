package Atividade5;

class Produto {
    String nome;
    private double precoCusto;
    private double precoVenda;
    private int qtdEstoque;
    //Setters
    public void setProduto(String nome, double precoCusto, double precoVenda, int qtdEstoque) {
        this.nome = nome;
        this.precoCusto = precoCusto;
        this.precoVenda = precoVenda;
        this.qtdEstoque = qtdEstoque;
    }
    //Getters
    public String getNome(){
        return nome;
    }
    public double getPrecoCusto(){
        return precoCusto;
    }
    public double getPrecoVenda(){
        return precoVenda;
    }
    public int getqtdEstoque(){
        return qtdEstoque;
    }
    
    //Metodos pedidos
    public double lucroPresumido(){
        return (precoVenda - precoCusto) * qtdEstoque;
    }

   public void vender(int quantidade){
    if(quantidade > this.qtdEstoque){
        System.out.println("Estoque insuficiente");
    } else{
        this.qtdEstoque -= quantidade;
        System.out.println("Venda realizada!");

        if(this.qtdEstoque == 0){
            System.out.println("Estoque zerado!");
        }
    }
}
}
