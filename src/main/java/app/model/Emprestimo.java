package app.model;

import java.time.LocalDate;

public class Emprestimo {

    private int id;
    private int livroId;
    private int usuarioId;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucaoReal;
    private String status;

    public Emprestimo() {
    }

    public Emprestimo(int livroId, int usuarioId, LocalDate dataEmprestimo, LocalDate dataDevolucaoPrevista) {
        this.livroId = livroId;
        this.usuarioId = usuarioId;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
        this.status = "ATIVO";
    }

    public Emprestimo(int id, int livroId, int usuarioId, LocalDate dataEmprestimo,
                      LocalDate dataDevolucaoPrevista, LocalDate dataDevolucaoReal, String status) {
        this.id = id;
        this.livroId = livroId;
        this.usuarioId = usuarioId;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
        this.dataDevolucaoReal = dataDevolucaoReal;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public int getLivroId() {
        return livroId;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

    public LocalDate getDataDevolucaoReal() {
        return dataDevolucaoReal;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Livro ID: " + livroId +
                " | Usuário ID: " + usuarioId +
                " | Empréstimo: " + dataEmprestimo +
                " | Devolução prevista: " + dataDevolucaoPrevista +
                " | Devolução real: " + dataDevolucaoReal +
                " | Status: " + status;
    }
}