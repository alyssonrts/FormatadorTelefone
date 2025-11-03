public class FormatadorTelefone {

   
    public static String formatar(String telefone) {
        if (telefone == null || telefone.isEmpty()) {
            return "Erro: número de telefone não pode ser nulo ou vazio.";
        }

        telefone = telefone.replaceAll("\\D", "");

        if (telefone.length() == 10) {
            
            return String.format("(%s) %s-%s",
                    telefone.substring(0, 2),
                    telefone.substring(2, 6),
                    telefone.substring(6));

        } else if (telefone.length() == 11) {
            
            return String.format("(%s) %s %s-%s",
                    telefone.substring(0, 2),
                    telefone.substring(2, 3),
                    telefone.substring(3, 7),
                    telefone.substring(7));

        } else {
            return "Erro: número de telefone inválido (deve ter 10 ou 11 dígitos).";
        }
    }

    public static String removerFormatacao(String telefone) {
        if (telefone == null) {
            return "";
        }

        return telefone.replaceAll("\\D", "");
    }

    public static void main(String[] args) {
        String fixo = "8196034879";
        String celular = "81999486975";

        System.out.println(formatar(fixo));   
        System.out.println(formatar(celular));

        System.out.println(removerFormatacao("(81) 9 9948-6975"));
    }
}