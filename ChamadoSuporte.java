public class ChamadoSuporte {

    private int id;
    private String titulo;
    private String descricao;
    private String prioridade;
    private String dataAbertura;
    private AtivoTI ativoRelacionado;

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

    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty()) {
            this.titulo = titulo;
        } else {
            System.out.println("Erro: Titulo invalido.");
        }
    }

    public String getTitulo() {
        return this.titulo;
    }

    public void setDescricao(String descricao) {
        if (descricao != null && !descricao.trim().isEmpty()) {
            this.descricao = descricao;
        } else {
            System.out.println("Erro: Descricao invalida.");
        }
    }

    public String getDescricao() {
        return this.descricao;
    }

    public void setPrioridade(String prioridade) {
        if ("ALTA".equals(prioridade) ||
            "MEDIA".equals(prioridade) ||
            "BAIXA".equals(prioridade)) {

            this.prioridade = prioridade;

            // Desafio 1
            if ("ALTA".equals(prioridade)) {
                if (this.ativoRelacionado != null) {
                    this.ativoRelacionado.setStatus("Manutenção");
                    System.out.println(
                        "Ativo enviado para Manutencao automaticamente."
                    );
                } else {
                    System.out.println(
                        "Aviso: Nao existe ativo vinculado."
                    );
                }
            }

        } else {
            System.out.println("Erro: Prioridade invalida.");
        }
    }

    public String getPrioridade() {
        return this.prioridade;
    }

    public void setDataAbertura(String dataAbertura) {
        if (dataAbertura != null &&
            !dataAbertura.trim().isEmpty()) {
            this.dataAbertura = dataAbertura;
        } else {
            System.out.println("Erro: Data de abertura invalida.");
        }
    }

    public String getDataAbertura() {
        return this.dataAbertura;
    }

    public void setAtivoRelacionado(AtivoTI ativoRelacionado) {
        if (ativoRelacionado != null) {
            this.ativoRelacionado = ativoRelacionado;
        } else {
            System.out.println(
                "Erro: Nao e possivel vincular um ativo nulo."
            );
        }
    }

    public AtivoTI getAtivoRelacionado() {
        return this.ativoRelacionado;
    }

    public void exibirDetalhes() {
        System.out.println("\n===== TICKET DE SUPORTE =====");
        System.out.println("ID: " + this.id);
        System.out.println("Titulo: " + this.titulo);
        System.out.println("Descricao: " + this.descricao);
        System.out.println("Prioridade: " + this.prioridade);
        System.out.println("Data: " + this.dataAbertura);

        if (this.ativoRelacionado != null) {
            System.out.println(
                "Ativo: " + this.ativoRelacionado.getModelo()
            );

            System.out.println(
                "Patrimonio: " +
                this.ativoRelacionado.getCodigoPatrimonio()
            );

            System.out.println(
                "Status: " + this.ativoRelacionado.getStatus()
            );

        } else {
            System.out.println("Nenhum ativo vinculado.");
        }
    }
}