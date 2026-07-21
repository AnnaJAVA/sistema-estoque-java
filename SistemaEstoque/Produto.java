package SistemaEstoque;


public class Produto {

    private String nome;
    private double preco;
    private int quantidade;
    
    public Produto (String nome, double preco, int quantidade){
        this.nome=nome;
        this.preco=preco;
        this.quantidade=quantidade;
    }

        public void mostrarProduto( ){
    System.out.println("Nome: " + getNome());
    System.out.println("Preço: " + getPreco());
    System.out.println("Quantidade: " + getQuantidade());
    }


    public String getNome(){
        return nome;
    }
    public void setNome(String novoNome){
        if(novoNome.isBlank()){
            System.out.println("Erro: Novo nome INVÁLIDO");
        }else{
            nome=novoNome;
        } 
    }


    public double getPreco(){
        return preco;
    }
    public void setPreco(double novoPreco){
        if (novoPreco < 0){
            System.out.println("Erro: preço inválido");
        }else{
            preco=novoPreco; 
        }

    }


    public int getQuantidade(){
        return quantidade;
    }
    public void setQuantidade(int novaquantidade){
        if(novaquantidade<0){
            System.out.println("Erro: Quantidade inválida");
        }else{
            quantidade=novaquantidade;
        }
    }



    public void adicionarEstoque(int quantidadeAdicionada){
        quantidade = quantidadeAdicionada+quantidade;
    }

     public void removerEstoque(int remover){

        if(remover <= quantidade){
        quantidade = quantidade-remover;
        }else{
        System.out.println("Estoque insuficiente");
        }
    }

}




        




