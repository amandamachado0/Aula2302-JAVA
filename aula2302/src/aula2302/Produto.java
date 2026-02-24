/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula2302;

/**
 *
 * @author IFSP
 */
public class Produto {
    private int id;
    private String nome;
    private int valor;
    
   public Produto(int id, String nome, int valor) {
       this.id = id;
       this.nome = nome;
       this.valor = valor;
   } 

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }
    
}
