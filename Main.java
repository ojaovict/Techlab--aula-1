public class Main {
    public static void main(String[] args) {

        AtivoTI server = new AtivoTI(
            1,
            "PAT-001",
            "Dell PowerEdge",
            "2023-05-10",
            "Ativo"
        );

        System.out.println("ESTADO INICIAL:");
        System.out.println(server);

        System.out.println("\nTESTANDO STATUS INVALIDO:");
        server.setStatus("Quebrado");

        System.out.println("\nALTERANDO STATUS:");
        server.setStatus("Em Manutenção");
        System.out.println(server);

        System.out.println("\nTESTANDO GARANTIA:");
        System.out.println(server.possuiGarantia(2024));

        System.out.println("\nDESCARTANDO ATIVO:");
        server.setStatus("Descartado");
        System.out.println(server);

        System.out.println("\nTENTANDO ALTERAR ATIVO DESCARTADO:");
        server.setStatus("Em Manutenção");
        System.out.println(server);
    }
}