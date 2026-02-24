/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula2302;

/**
 *
 * @author IFSP
 */
public class Aula2302 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

    Funcionários f1 = new Funcionários();
    f1.setCodigo(1);
    f1.setNome("Amanda");
    f1.setSalario(5000);

    conjuge cf1 = new conjuge();
    cf1.setNome("Maria");
    cf1.setDependenteIR(true);

    f1.setConjuge(cf1);

    System.out.println(f1.getNome());
    System.out.println(f1.getConjuge().getNome());
}
}
