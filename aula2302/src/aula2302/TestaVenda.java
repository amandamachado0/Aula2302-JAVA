/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula2302;

/**
 *
 * @author IFSP
 */
public class TestaVenda {
    public static void main(String[] args) {
    Produto p1 = new Produto(1, "arroz", 25);
    Produto p2 = new Produto(2, "Feijão", 4);
    Produto p3 = new Produto(3, "batata kg", 3);
    Produto p4 = new Produto(4, "Carne", 22);
    
    Venda v = new Venda(1);
    v.adicionarItem(new Item(p1, 1));
    v.adicionarItem(new Item(p3, 6));

    System.out.println("Valor total da venda: " + v.getvalorTotal());
       
    } 
}