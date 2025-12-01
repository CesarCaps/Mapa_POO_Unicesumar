package questao5;

public class Questao5 {
    public static interface avaliacao{
        String avaliarDesempenho();
    }
    public static class Pessoa{
        private String nomePessoa;
        public Pessoa(String nomePessoa){
            this.nomePessoa = nomePessoa;
        }
        public String getNome(){
            return nomePessoa;
        }
    }

    public static class Aluno extends Pessoa implements avaliacao{
        private String curso;

        public Aluno (String nomePessoa, String curso){
            super(nomePessoa);
            this.curso = curso;
        }
        public String getCurso(){
            return curso;
        }
        @Override
        public String avaliarDesempenho(){
            return "Aluno "+ getNome() + " está aprovado";
        }

    }

        //Método principal de execução do programa
    public static void main(String[] args) {
        Aluno novoAluno = new Aluno ("Cesar Augusto", "Análise e Desenvolvimento de Sistemas");
    
        System.out.println("Questão 5 -> Interface\n" + 
                        "Crie uma interface Avaliado com o método avaliarDesempenho().\n" +
                        "Faça a classe Aluno implementar a interface, retornando uma mensagem personalizada, por exemplo: \"Aluno [seu nome] obteve ótimo desempenho!\n" + 
                        "No main, invoque esse método para o seu objeto Aluno.\n");
        System.out.println("Apresentação do Aluno: ");
        System.out.println(novoAluno.avaliarDesempenho());

    }
   
}
