// 1 - Cadastrar jogo 2 - Listar jogos 3 - Buscar jogo 4 - Remover jogo 0 - Sair
import java.util.Scanner;
import java.util.ArrayList;


public class App {
    public static void main(String[] args) throws Exception {
        Scanner leitor = new Scanner(System.in);
        ArrayList<String> listaJogos = new ArrayList<>();
        
        boolean continuar = true;

        System.out.println("Bem-Vindo ao seu Sistema de Cadastro de Jogos! ");
        while (continuar) {
            System.out.println("\n------------Menu------------");

            System.out.println("1- Cadastrar jogo");
            System.out.println("2- Listar jogos");
            System.out.println("3- Buscar jogo");
            System.out.println("4- Deletar");
            System.out.println("0- Sair");
            System.out.print("Escolha uma das opções acima: ");
            char opcao = leitor.next().charAt(0);
            
            leitor.nextLine();
            
            switch (opcao) {
                
                case '1':
                    System.out.print("Cadastre seu jogo: ");
                    String cadastrarJogo = leitor.nextLine();
                    listaJogos.add(cadastrarJogo);
                    System.out.println("Jogo cadastrado!");

                    break;
                case '2':
                    if(listaJogos.isEmpty()){
                        System.out.println("Não foi possível encontrar nenhum jogo com esse nome!");
                    }else{
                        for(int i = 0; i < listaJogos.size(); i++){
                            System.out.println((i + 1) + "- " + listaJogos.get(i));
                        }
                    }
                break;
                
                case '3':
                    System.out.println("Digite o nome do jogo que quer buscar: ");

                    String jogoNome = leitor.nextLine();

                        if (listaJogos.isEmpty()) {
                            
                        System.out.println("Não ha nenhum jogo com esse nome...");
                        
                     }else{

                            for(int i = 0; i < listaJogos.size(); i++){

                                if(jogoNome == listaJogos.get(i)){
                                    System.out.println("Tente escreve-lo da forma correta. Não há um jogo com esse nome!");
                                }else{
                                    System.out.println((i + 1) + "- " + listaJogos.get(i));
                                    System.out.println("Aqui está o jogo buscado.");
                                }
                        }
                     }
                    break;

                case '4':
                    if (listaJogos.isEmpty()) {
                        System.out.println("Não há jogos cadastrados no momento...");
                    }else{
                        for(int i = 0; i < listaJogos.size(); i++){
                            System.out.println((i + 1) + "- " + listaJogos.get(i));
                        }
                        System.out.print("Digite qual jogo que você deseja remover: ");
                        int indice = leitor.nextInt();

                        if (indice > 0 && indice <= listaJogos.size()) {
                            listaJogos.remove(indice - 1);
                            System.out.println("Jogo removido com sucesso!");
                        }else{
                            System.out.println("Não foi possível remover nenhum jogo.");
                        }              
                        }
                    break;
                
                case '0':
                    System.out.println("Ok, espero ter ajudado. \n Saindo...");
                    continuar = false;
                    break;
            
                default:
                    break;
            }
        }
        leitor.close();
    }
}
