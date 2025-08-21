package br.fiap.modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TesteDesoesa {
    public static void main(String[] args) {

        DespesaDAO dao = new DespesaDAO();
        DateTimeFormatter mascara = DateTimeFormatter.ofPattern("dd/MM/yyyy");

//        Despesa despesa = new Despesa();
//        despesa.setId(103L);
//        despesa.setDescricao("Mosntro");
//        despesa.setValor(15.00);
//        despesa.setCategoria(new Categoria(4L, ""));
//        despesa.setData(LocalDate.parse("21/08/2025", mascara));
//        dao.inserir(despesa);

        List<Despesa> lista = dao.lista();
        for (Despesa despesa : lista) {
            System.out.println(despesa.getId());
            System.out.println(despesa.getDescricao());
            System.out.println(despesa.getValor());
            System.out.println(despesa.getData());
            System.out.println(despesa.getCategoria().getId());
            System.out.println("=================================");
        }
    }
}
