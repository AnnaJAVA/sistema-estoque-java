package SistemaEstoque;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.InputMismatchException;


public class Main {
public static void main(String[] args) {

  Scanner sc = new Scanner(System.in);

  System.out.println("Digite a senha do banco de dados: ");
  String senha = sc.nextLine();

  String url = "jdbc:mysql://localhost:3306/estoque";
  String usuario = "root";

  try{
    Connection C = DriverManager.getConnection(url,usuario,senha);
    System.out.println("Conectou ao banco de dados!");
    
  int opcao = -1;
  while (opcao !=0) {

    try{

    System.out.println("Olá, Bem vinda ao Sistema de estoque. O que deseja realizar? ");
  System.out.print("1: Buscar \n"+
     "2: Alterar preço \n" + 
     "3: Alterar quantidade \n" +
     "4: Adicionar quantidade \n" +
     "5: Remover quantidade \n"+
     "6: Cadastrar produto \n"+
     "7: Remover produto \n"+
     "8: Mudar nome do produto \n"+
     "9: Mostrar todos os produtos \n"+
     "0: sair\n");
     opcao = sc.nextInt();
     sc.nextLine();
    

     switch (opcao) {
      case 1:{
        boolean achou= false;
          System.out.println("Digite o nome do produto: ");
          String pesquisarNome= sc.nextLine();

            PreparedStatement molde = C.prepareStatement("SELECT * FROM produtos WHERE nome = ?");
            molde.setString(1, pesquisarNome);
            ResultSet res = molde.executeQuery();
            while (res.next()) {  
              achou = true;
              System.out.println(res.getString("nome") + " - "
              + res.getInt("quantidade") + " - " + res.getDouble("preco"));
            }
            res.close();
            molde.close();

              if (!achou) {
            System.out.println("Produto não encontrado.");
            }

        System.out.println("Aperte enter para voltar para o menu. ");
        sc.nextLine();  
      }
    
      break;
    
      case 2:{

        boolean achou = false;
        System.out.println("Digite o nome do produto que deseja alterar o preço: ");
        String pesquisarNome= sc.nextLine();

        PreparedStatement moldepreco = C.prepareStatement("SELECT * FROM produtos WHERE nome = ?");
          moldepreco.setString(1, pesquisarNome);
          ResultSet res = moldepreco.executeQuery();
          while (res.next()) {  
          achou = true;
          System.out.println(res.getString("nome") + " - "
          + res.getInt("quantidade") + " - " + res.getDouble("preco"));


           
          System.out.println("Qual o novo preço?");
          double novoPreco = sc.nextDouble();
          sc.nextLine();

                 if  (novoPreco < 0){
              System.out.println("Erro! O preço é inválido, confira o valor e tente novamente.");
              break;
            } 

             PreparedStatement alterarpreco = C.prepareStatement("UPDATE produtos SET preco = ? WHERE nome = ?");
              alterarpreco.setDouble(1, novoPreco );
              alterarpreco.setString(2, pesquisarNome);
              alterarpreco.executeUpdate();
              System.out.println("Preço alterado com sucesso!");
              alterarpreco.close();
            }
            res.close();
            moldepreco.close();
            

            if (!achou) {
            System.out.println("Produto não encontrado.");
          }
        System.out.println("Aperte enter para voltar para o menu. ");
        sc.nextLine();
      }
  
      break;

      case 3:{
  
        boolean achou = false;
        System.out.println("Digite o nome do produto que deseja alterar a quantidade: ");
        String pesquisarNome= sc.nextLine();
        PreparedStatement moldequantidade = C.prepareStatement("SELECT * FROM produtos WHERE nome = ?");
          moldequantidade.setString(1, pesquisarNome);
          ResultSet r = moldequantidade.executeQuery();
          while (r.next()) {  
           achou = true;
          System.out.println(r.getString("nome") + " - "
          + r.getInt("quantidade") + " - " + r.getDouble("preco"));

            
         System.out.println("Qual a nova quantidade do produto?");
          int novaquantidade = sc.nextInt();
         sc.nextLine();

              if  (novaquantidade < 0){
              System.out.println("Erro! A quantidade é inválida, confira o valor e tente novamente.");
              break;
            } 
         
        PreparedStatement alterarquantidade = C.prepareStatement("UPDATE produtos SET quantidade = ? WHERE nome = ?");
          alterarquantidade.setInt(1, novaquantidade);
          alterarquantidade.setString(2, pesquisarNome);
          alterarquantidade.executeUpdate();
          System.out.println("Quantidade alterada com sucesso!");
          alterarquantidade.close();
          }
        r.close();
        moldequantidade.close();

        if (!achou) {
        System.out.println("Produto não encontrado.");
        }
        
      System.out.println("Aperte enter para voltar para o menu. ");
      sc.nextLine();
      }        
    break;
      case 4: {
        boolean achou = false;
          System.out.println("Digite o nome do produto que deseja adicionar quantidade: ");
          String pesquisarNome = sc.nextLine();
        PreparedStatement moldeadd = C.prepareStatement("SELECT * FROM produtos WHERE nome = ?");
          moldeadd.setString(1, pesquisarNome);
          ResultSet re = moldeadd.executeQuery();
          while (re.next()) {  
          System.out.println(re.getString("nome") + " - "
          + re.getInt("quantidade") + " - " + re.getDouble("preco"));
          achou = true;

          System.out.println("Qual a quantidade do produto que deseja adicionar? ");
          int quantidadeAdicionada = sc.nextInt();
          sc.nextLine();

               if  (quantidadeAdicionada <= 0){
              System.out.println("Erro! A quantidade é inválida, confira o valor e tente novamente.");
              break;
            } 
         
          
        PreparedStatement addquantidade = C.prepareStatement("UPDATE produtos SET quantidade = quantidade + ? WHERE nome = ?");
          addquantidade.setInt(1, quantidadeAdicionada);
          addquantidade.setString(2, pesquisarNome);
          addquantidade.executeUpdate();
          System.out.println("Quantidade adicionada com sucesso!");
          addquantidade.close();
          }
        re.close();
        moldeadd.close();
        if (!achou) {
      System.out.println("Produto não encontrado.");
      }
    
      System.out.println("Aperte enter para voltar para o menu. ");
      sc.nextLine();
    
      }
    break;
        case 5:{
          boolean achou = false;
          System.out.println("Digite o nome do produto que deseja remover quantidade: ");
          String pesquisarNome= sc.nextLine();
        PreparedStatement molderemover = C.prepareStatement("SELECT * FROM produtos WHERE nome = ?");
          molderemover.setString(1, pesquisarNome);
          ResultSet resp= molderemover.executeQuery();
         while (resp.next()) {  
          System.out.println(resp.getString("nome") + " - "
          + resp.getInt("quantidade") + " - " + resp.getDouble("preco"));
            achou = true;
          
  
          System.out.println("Quantidade de produtos que deseja apagar?");
          int remover= sc.nextInt();
            sc.nextLine();

            if  (remover > resp.getInt("quantidade") || remover < 0){
              System.out.println("Erro! A quantidade Invalida, confira o estoque e tente novamente.");
              break;
            }

        PreparedStatement removerquantidade = C.prepareStatement("UPDATE produtos SET quantidade = quantidade - ? WHERE nome = ?");
          removerquantidade.setInt(1, remover);
          removerquantidade.setString(2, pesquisarNome);
          removerquantidade.executeUpdate();
          System.out.println("Quantidade removida com sucesso!");
          removerquantidade.close();
         }
          
          resp.close();
          molderemover.close();

         if (!achou) {
          System.out.println("Produto não encontrado.");
         }


        System.out.println("Aperte enter para voltar para o menu. ");
        sc.nextLine();
       
      }
    
      break;

      case 6:{
        boolean achou = false;
        System.out.println("Qual o nome do novo produto?");
        String novoProduto= sc.nextLine();
        PreparedStatement produto = C.prepareStatement("SELECT * FROM produtos WHERE nome = ?");
          produto.setString(1, novoProduto);
          ResultSet resp= produto.executeQuery();
          while (resp.next()){
          achou = true;
        }
  
        produto.close();

        if (achou){
              System.out.println("Produto já cadastrado no estoque.");
              }else{
              System.out.println("Qual o preço?");
              double precodonovoP= sc.nextDouble();
              
              System.out.println("Qual a quantidade do produto em estoque?");
              int quantidadenovoP= sc.nextInt();
              sc.nextLine();

                 if  ( precodonovoP <= 0  ||  quantidadenovoP <= 0){
              System.out.println("Erro! O preço ou a quantidade é inválido, confira o valor e tente novamente.");

                 }else{
              PreparedStatement ps = C.prepareStatement("INSERT INTO produtos (nome, preco, quantidade) VALUES (?, ?, ?)");
                ps.setString(1, novoProduto);
                ps.setDouble(2, precodonovoP);
                ps.setInt(3, quantidadenovoP);
                ps.executeUpdate();
                ps.close();
                System.out.println(novoProduto + " - " + precodonovoP + " - " + quantidadenovoP + " Cadastrado com sucesso!");
                 }
            }
            System.out.println("Aperte enter para voltar para o menu. ");
        sc.nextLine();
            resp.close();
      }
      break;

      case 7: {
        boolean achou = false;

        System.out.println("Qual produto deseja remover? ");
        String removerProduto = sc.nextLine();

      PreparedStatement moldeRemoverP = C.prepareStatement("SELECT * FROM produtos WHERE nome = ?");
        moldeRemoverP.setString(1, removerProduto);
        ResultSet rs = moldeRemoverP.executeQuery();
          while (rs.next()) {
            System.out.println("Produto encontrado: " + rs.getString("nome") + " - "
            + rs.getInt("quantidade") + " - " + rs.getDouble("preco"));
            System.out.println("Deseja realmente remover do estoque? Sim=1 ou Não=2?");
            int resposta = sc.nextInt();
            sc.nextLine();
              if (resposta ==1){
                PreparedStatement moldeDeletar = C.prepareStatement("DELETE FROM produtos WHERE nome = ?");
                moldeDeletar.setString(1, removerProduto);
                moldeDeletar.executeUpdate();
                System.out.println(removerProduto + " removido do estoque com sucesso!");
                moldeDeletar.close();
              } else {
                System.out.println("Produto não removido do estoque.");
              }
              achou = true;
            }
            rs.close();
            moldeRemoverP.close();


        if (!achou) {
        System.out.println("Produto não encontrado.");
       }
      
            System.out.println("Aperte enter para voltar para o menu. ");
            sc.nextLine();

} 

break;

      case 8: {
        boolean achou = false;
        System.out.println("Digite o nome do produto que deseja alterar: ");
        String pesquisarNome= sc.nextLine();

        PreparedStatement moldeAlteraM = C.prepareStatement("SELECT * FROM produtos WHERE nome = ?");
        moldeAlteraM.setString(1, pesquisarNome);
        ResultSet rs = moldeAlteraM.executeQuery();
          while (rs.next()) {
          System.out.println("Produto encontrado: " + rs.getString("nome") + " - "
          + rs.getInt("quantidade") + " - " + rs.getDouble("preco"));

        achou = true;

          PreparedStatement moldemudarN = C.prepareStatement("UPDATE produtos SET nome = ? WHERE nome = ?");
          System.out.println("Digite o novo nome do produto:");
          String novoNome = sc.nextLine();
          moldemudarN.setString(1, novoNome);
          moldemudarN.setString(2, pesquisarNome);
          moldemudarN.executeUpdate();
          System.out.println(pesquisarNome + " agora é " + novoNome);
          moldemudarN.close();
          
        }
        rs.close();
        moldeAlteraM.close();
          

        if (!achou){
          System.out.println("Produto não encontrado.");
        }
    
        System.out.println("Aperte enter para voltar para o menu. ");
        sc.nextLine();
      }    
      break;

      case 9:{
          Statement st = C.createStatement();
          ResultSet rps = st.executeQuery("SELECT * FROM produtos");
          while (rps.next()) {
            System.out.println(rps.getString("nome") + " - "
            + rps.getInt("quantidade") + " - " + rps.getDouble("preco"));
            }
            rps.close();
            st.close();


        System.out.println("Aperte enter para voltar para o menu. ");
        sc.nextLine();  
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
  } catch(InputMismatchException e){
      System.out.println("Digite um número!!! ");
      sc.nextLine();                       
    System.out.println("Aperte enter para voltar as opções...");
    sc.nextLine(); 
    }
  }
    C.close();
   }catch(SQLException e){
    System.out.println("Erro!!! " + e.getMessage());
  } 
} 
}