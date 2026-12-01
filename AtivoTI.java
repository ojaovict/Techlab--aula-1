public class AtivoTI {

    private int id;
    private String codigoPatrimonio;
    private String modelo;
    private String dataAquisicao;
    private String status;

    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        } else {
            System.out.println("Erro: ID deve ser positivo.");
        }
    }

    public int getId() {
        return this.id;
    }

    public void setCodigoPatrimonio(String codigoPatrimonio) {
        if (codigoPatrimonio != null &&
            !codigoPatrimonio.trim().isEmpty()) {
            this.codigoPatrimonio = codigoPatrimonio;
        } else {
            System.out.println("Erro: Codigo de patrimonio invalido.");
        }
    }

    public String getCodigoPatrimonio() {
        return this.codigoPatrimonio;
    }

    public void setModelo(String modelo) {
        if (modelo != null && !modelo.trim().isEmpty()) {
            this.modelo = modelo;
        } else {
            System.out.println("Erro: Modelo invalido.");
        }
    }

    public String getModelo() {
        return this.modelo;
    }

    public void setDataAquisicao(String dataAquisicao) {
        if (dataAquisicao != null &&
            !dataAquisicao.trim().isEmpty()) {
            this.dataAquisicao = dataAquisicao;
        } else {
            System.out.println("Erro: Data de aquisicao invalida.");
        }
    }

    public String getDataAquisicao() {
        return this.dataAquisicao;
    }

    public void setStatus(String status) {
        if ("Disponível".equals(status) ||
            "Em Uso".equals(status) ||
            "Manutenção".equals(status)) {

            this.status = status;

        } else {
            System.out.println("Erro: Status '" + status +
                               "' invalido para o sistema.");
        }
    }

    public String getStatus() {
        return this.status;
    }

    public void exibirDetalhes() {
        System.out.println("----- ATIVO DE TI -----");
        System.out.println("ID: " + this.id);
        System.out.println("Patrimonio: " + this.codigoPatrimonio);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Data de aquisicao: " + this.dataAquisicao);
        System.out.println("Status: " + this.status);
    }
}