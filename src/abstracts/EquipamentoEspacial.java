package abstracts;

public abstract class EquipamentoEspacial {
    private int id;
    private String nome;
    private String status;

    public EquipamentoEspacial(int id, String nome, String status) {
        this.id = id;
        this.nome = nome;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public abstract String diagnosticar();

    public String exibirResumo() {
        return "ID: " + id + " | Nome: " + nome + " | Status: " + status;
    }
}
