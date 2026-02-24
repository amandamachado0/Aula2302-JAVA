/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula2302;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author IFSP
 */
public class Venda {
    private int id;
    private int valorTotal;
    private String formaPagamento;
    private Item item;
    private List<Item> itens;
    
    public Venda(int id) {
    this.id = id;
    this.itens = new ArrayList();
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }
    
   public void adicionarItem(Item i) {
    itens.add(i); // adiciona item à lista
} 
        
    public int getvalorTotal() {
        int valorTotal = 0;
        for (Item i : itens) {
        //quantidade * valor do produto
        int totalItem = i.getQuantidade() * i.getProduto().getValor();
        valorTotal += totalItem;
        
       }
        return valorTotal; // retorna o valor total
    }
    }

