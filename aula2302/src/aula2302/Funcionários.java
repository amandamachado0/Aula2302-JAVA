/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula2302;

/**
 *
 * @author IFSP
 */
public class Funcionários {
    private int codigo;
    private String nome;
    private int salario;
    private conjuge conjuge;

    public conjuge getConjuge() {
        return conjuge;
    }

    public void setConjuge(conjuge conjuge) {
        this.conjuge = conjuge;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setSalario(int salario) {
        this.salario = salario;
    }

    public int getSalario() {
        return salario;
    }
}

  