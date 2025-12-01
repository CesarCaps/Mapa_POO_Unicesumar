package questao4;

public class Questao4 {
    public static class Pessoa{
        private String nomePessoa;

        public Pessoa(String nomePessoa){
            this.nomePessoa = nomePessoa;
        }


        public String getNome(){
            return nomePessoa;
        }
        public String apresentar(){
            return "olá, eu sou o professor "+ this.nomePessoa;
        }
    }


    // Criando classe Aluno
    public static class Aluno extends Pessoa {
        private String curso;

        //Método para inicializar os atributos
        public Aluno(String nomePessoa, String curso){
            super(nomePessoa);
            this.curso = curso;
        }
        //Métodos de acesso aos dados
        public String getCurso(){
            return curso;
        }
        @Override
        public String apresentar(){
            return "olá, sou o aluno "+ getNome() + " do curso de " + this.curso;
        }
    }
    public static class Professor extends Pessoa {
        private String disciplina;

        public Professor(String nomePessoa, String disciplina){
            super(nomePessoa);
            this.disciplina = disciplina;
        }

        public String getDisciplina(){
            return disciplina;
        }

        @Override
        public String apresentar(){
            return "Muito prazer! eu sou o professor " + getNome() + " da disciplina de " + this.disciplina;
        }


    }

    
        //Método principal de execução do programa
    public static void main(String[] args) {
        Aluno novoAluno = new Aluno ("Cesar Augusto", "Análise e Desenvolvimento de Sistemas");
        Professor novoProfessor = new Professor("Fábio Candido", "Programação Orientada a Objeto");
        System.out.println("Questão 4 -> Polimorfismo\n"+
        "Na classe Pessoa, crie o método apresentar().\n"+
        "Sobrescreva esse método em Aluno e Professor, retornando apresentações personalizadas.\n"+
        "No main, chame apresentar() para seu objeto Aluno e para o objeto Professor, demonstrando polimorfismo.");
        System.out.println("Apresentação do Aluno: ");
        System.out.println(novoAluno.apresentar());

        System.out.println("Apresentação do Professor ");
        System.out.println(novoProfessor.apresentar());


    }
        
      
}


