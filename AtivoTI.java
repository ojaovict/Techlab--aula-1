public class AtivoTI {
    private int id;
    private String codigoPatrimonio;
    private String modelo;
    private String dataAquisicao;
    private String status;

    public AtivoTI(int id, String codigoPatrimonio,
                   String modelo, String dataAquisicao,
                   String status) {
        this.id = id;
        this.setCodigoPatrimonio(codigoPatrimonio);
        this.setModelo(modelo);
        this.dataAquisicao = dataAquisicao;
        this.setStatus(status);
    }

    public int getId() {
        return id;
    }

    public String getCodigoPatrimonio() {
        return codigoPatrimonio;
    }

    public String getModelo() {
        return modelo;
    }

    public String getDataAquisicao() {
        return dataAquisicao;
    }

    public String getStatus() {
        return status;
    }

    public void setCodigoPatrimonio(String codigoPatrimonio) {
        if (codigoPatrimonio != null &&
            !codigoPatrimonio.trim().isEmpty()) {
            this.codigoPatrimonio = codigoPatrimonio;
        } else {
            System.out.println("ERRO: Patrimonio invalido.");
        }
    }

    public void setModelo(String modelo) {
        if (modelo != null && !modelo.trim().isEmpty()) {
            this.modelo = modelo;
        } else {
            System.out.println("ERRO: Modelo invalido.");
        }
    }

    public void setStatus(String status) {
        if (this.status != null && this.status.equals("Descartado")) {
            System.out.println("ERRO: Ativo descartado nao pode ser alterado.");
            return;
        }

        if (status != null &&
            (status.equals("Ativo") ||
             status.equals("Em Manutenção") ||
             status.equals("Descartado"))) {
            this.status = status;
        } else {
            System.out.println("ERRO: Status invalido.");
        }
    }

    public boolean possuiGarantia(int anoAtual) {
        int anoAquisicao = Integer.parseInt(
            dataAquisicao.substring(0, 4)
        );

        return anoAtual - anoAquisicao < 3;
    }

    @Override
    public String toString() {
        return String.format(
            "[ID: %d] PAT: %-10s | MOD: %-15s | STATUS: %s",
            id, codigoPatrimonio, modelo, status
        );
    }
}