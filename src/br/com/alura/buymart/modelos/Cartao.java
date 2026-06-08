package br.com.alura.buymart.modelos;

public class Cartao {
    private double saldo;

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void descontar(double preco){
        double novoSaldo = getSaldo() - preco;
        setSaldo(novoSaldo);
    }
    public boolean comprar(double preco){
        if(getSaldo() < preco){
            System.out.println("Saldo insuficiente");
            return false;
        }else{
            descontar(preco);
            System.out.println("Compra realizada!");
            return true;
        }
    }
}
