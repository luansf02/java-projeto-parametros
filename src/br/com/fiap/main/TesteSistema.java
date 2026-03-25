package br.com.fiap.main;

import br.com.fiap.entities.Colaborador;
import br.com.fiap.entities.Empresa;
import br.com.fiap.entities.Endereco;

import javax.swing.*;

public class TesteSistema {
    //String
    static String texto(String j){
        return JOptionPane.showInputDialog(j);
    }
    //int
    static int inteiro(String j){
        return Integer.parseInt(JOptionPane.showInputDialog(j));
    }
    //double
    static double real(String j){
       return Double.parseDouble(JOptionPane.showInputDialog(j));
    }


    //psvm
    public static void main(String[] args) {

        //instanciar objetos
        //String nome, int numeroRegistro, String cpf, String cargo, double salario
        Colaborador objColaborador = new Colaborador(
                texto("Informe o nome do colaborador"),
                inteiro("Número de registro"),
                texto("CPF"),
                texto("Cargo"),
                real("Salário")
        );

        //String logradouro, int numero, String cep, String complemento, String bairro, String cidade, String estado
        Endereco objEndereco = new Endereco(
                texto("Logradouro"),
                inteiro("Número"),
                texto("CEP"),
                texto("Complemento"),
                texto("Bairro"),
                texto("Cidade"),
                texto("Estado")
        );



        //String cnpj, String nomeFantasia, String razaoSocial, String segmento
        Empresa objEmpresa = new Empresa(
                texto("CNPJ"),
                texto("Nome fantasia"),
                texto("Razão social"),
                texto("Segmento")
        );

        //sout
        System.out.println(objColaborador+""+objEmpresa);


    }
}
