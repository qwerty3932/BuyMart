import br.com.alura.buymart.modelos.Cartao;
import br.com.alura.buymart.modelos.Produto;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        //Aplicativo de compras

        Cartao cartaoUser = new Cartao();
        List<Produto> compras = new ArrayList<Produto>();
        boolean running = true;
        Scanner sc = new Scanner(System.in);
        double input;
        String descricao;
        double preco;

        System.out.println("Digite limite do cartão:");
        input = sc.nextDouble();
        cartaoUser.setSaldo(input);

        while(running){
            System.out.println("Digite a descrição da compra:");
            descricao = sc.next();
            System.out.println("Digite o valor da compra:");
            input = sc.nextDouble();
            if(cartaoUser.comprar(input)){
                Produto novoProduto = new Produto(descricao, input);
                compras.add(novoProduto);
            }else{
                break;
            }

            System.out.println("Digite 0 para sair ou 1 para continuar");
            input = sc.nextInt();
            if(input != 1){
                running = false;
            }
        }

        compras.sort(Comparator.comparing(Produto::getPreco));
        String linha = "*************";
        System.out.println(linha+"\nCOMPRAS REALIZADAS:\n");
        for(Produto item : compras){
            System.out.println(item.toString());
        }
        System.out.println("\n"+linha);

        System.out.println("Saldo do cartão: "+ cartaoUser.getSaldo());

    }
}