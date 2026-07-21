package SistemaEstoque;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
public static void main(String[] args) {

  ArrayList <Produto> estoque = new ArrayList<>();

  Produto p1 = new Produto("Camisa",50,200);
  Produto p2 = new Produto("Calça",100,50);
  Produto p3 = new Produto("Tênis",300,20);

  estoque.add(p1);
  estoque.add(p2);
  estoque.add(p3);


  Scanner sc = new Scanner(System.in);

  int opcao = -1;
  while (opcao !=0) {

    System.out.println("Olá, Bem vinda ao Sistema de estoque. O que deseja realizar? ");
  System.out.print("1: Buscar \n"+
     "2: Alterar preço \n" + 
     "3: Alterar quantidade \n" +
     "4: Adicionar quantidade \n" +
     "5: Remover quantidade \n"+
     "6: Cadastrar produto \n"+
     "7: Remover produto \n"+
     "8: Mudar nome do produto \n"+
     "0: sair\n");
     opcao = sc.nextInt();
     sc.nextLine();


     switch (opcao) {
      case 1:{
        boolean achou= false;
          System.out.println("Digite o nome do produto: ");
          String pesquisarNome= sc.nextLine();

        for (int i = 0; i < estoque.size(); i++ ){
          Produto p= estoque.get(i);

            if(p.getNome().equalsIgnoreCase(pesquisarNome)){

            achou = true;
          
            p.mostrarProduto();

            System.out.println("Aperte enter para voltar para o menu. ");
              sc.nextLine();

            break;
            }
  
      }
                  if (!achou) {
            System.out.println("Produto não encontrado.");
        }
      }
      break;
    
      case 2:{

        boolean achou = false;
        System.out.println("Digite o nome do produto que deseja alterar o preço: ");
        String pesquisarNome= sc.nextLine();
        for (int i = 0; i < estoque.size(); i++ ){
        Produto p= estoque.get(i);
        if(p.getNome().equalsIgnoreCase(pesquisarNome)){
          achou = true;

        p.mostrarProduto();
          
        System.out.println("Qual o novo preço?");
        double novoPreco = sc.nextDouble();
        sc.nextLine();
        p.setPreco(novoPreco);
        
        p.mostrarProduto();

        System.out.println("Aperte enter para voltar para o menu. ");
        sc.nextLine();
        break;
        }
  
      }
      if (!achou) {
    System.out.println("Produto não encontrado.");
}
      }
  
      break;

      case 3:{
   
        boolean achou = false;
        System.out.println("Digite o nome do produto que deseja alterar a quantidade: ");
        String pesquisarNome= sc.nextLine();

        for (int i = 0; i < estoque.size(); i++ ){
        Produto p= estoque.get(i);

        if(p.getNome().equalsIgnoreCase(pesquisarNome)){
          achou = true;
        
        System.out.println("Qual a nova quantidade do produto?");
        int novaquantidade = sc.nextInt();
        sc.nextLine();
        p.setQuantidade(novaquantidade);

        p.mostrarProduto();

        System.out.println("Aperte enter para voltar para o menu. ");
        sc.nextLine();

        break;
        }
      }
    if (!achou) {
    System.out.println("Produto não encontrado.");
}
      }
            
      break;

case 4: {

    boolean achou = false;

    System.out.println("Digite o nome do produto que deseja adicionar quantidade: ");
    String pesquisarNome = sc.nextLine();

    for (int i = 0; i < estoque.size(); i++) {

        Produto p = estoque.get(i);

        if (p.getNome().equalsIgnoreCase(pesquisarNome)) {

            achou = true;

            System.out.println("Qual a quantidade de produtos adicionados? ");
            int quantidadeAdicionada = sc.nextInt();
            sc.nextLine();

            p.adicionarEstoque(quantidadeAdicionada);

            p.mostrarProduto();

            System.out.println("Aperte enter para voltar para o menu. ");
           sc.nextLine();

            break;
        }
    }

    if (!achou) {
        System.out.println("Produto não encontrado.");
    }

}
break;

      case 5:{
        boolean achou = false;

        System.out.println("Digite o nome do produto que deseja remover quantidade: ");
        String pesquisarNome= sc.nextLine();

        for (int i = 0; i < estoque.size(); i++ ){
        Produto p= estoque.get(i);

        if(p.getNome().equalsIgnoreCase(pesquisarNome)){
          achou = true;
        
        System.out.println("Quantidade de produtos que deseja apagar?");
        int remover= sc.nextInt();
          sc.nextLine();

        p.removerEstoque(remover);
        p.mostrarProduto();

        System.out.println("Aperte enter para voltar para o menu. ");
        sc.nextLine();
        break;
        }
      }
               if (!achou) {
        System.out.println("Produto não encontrado.");
    }
      }
    
      break;

      case 6:{
        System.out.println("Qual o nome do novo produto?");
        String novoProduto= sc.nextLine();
        System.out.println("Qual o preço?");
        double precodonovoP= sc.nextDouble();
        System.out.println("Qual a quantidade do produto em estoque?");
        int quantidadenovoP= sc.nextInt();
        sc.nextLine();
        estoque.add(new Produto(novoProduto,precodonovoP,quantidadenovoP));
        for(int a = 0; a <estoque.size(); a++){
        System.out.println(estoque.get(a).getNome());}
        System.out.println("Aperte enter para voltar para o menu. ");
        sc.nextLine();
        }
      break;

      case 7: {
    boolean achou = false;

    System.out.println("Qual produto deseja remover? ");
    String removerProduto = sc.nextLine();

    for (int i = 0; i < estoque.size(); i++) {
        Produto rp = estoque.get(i);

        if (rp.getNome().equalsIgnoreCase(removerProduto)) {
            achou = true;
            estoque.remove(i);

            for (int a = 0; a < estoque.size(); a++) {
                System.out.println(estoque.get(a).getNome());
                
            }
            System.out.println("Aperte enter para voltar para o menu. ");
             sc.nextLine();

            break;   
        }
    }

    if (!achou) {
        System.out.println("Produto não encontrado.");
    }

} 

break;

      case 8: {
        boolean achou = false;
        System.out.println("Digite o nome do produto que deseja alterar: ");
        String pesquisarNome= sc.nextLine();

        for (int i = 0; i < estoque.size(); i++ ){
        Produto p= estoque.get(i);

        if(p.getNome().equalsIgnoreCase(pesquisarNome)){
          achou = true;
        System.out.println("Novo nome do produto? ");
        String novoNome = sc.nextLine();

        p.setNome(novoNome);
        
        p.mostrarProduto();
        
        System.out.println("Aperte enter para voltar para o menu. ");
        sc.nextLine();
        break;
        }
        }
        if (!achou){
    System.out.println("Produto não encontrado.");
}  
      }    
      break;

      case 0:{
        System.out.println("Saindo...");
      }
      break;
        
      default:
        System.out.println("Opção inválida.");
        break;
    }
  }
} 
}