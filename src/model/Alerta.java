package model;

public class Alerta {
    private String nivel;
    private String mensagem;

    public Alerta(String nivel, String mensagem) {
        this.nivel = nivel;
        this.mensagem = mensagem;
    }

    public String getNivel() {
        return nivel;
    }

    public String getMensagem() {
        return mensagem;
    }

    public String exibir() {
        return "[" + nivel + "] " + mensagem;
    }
}
