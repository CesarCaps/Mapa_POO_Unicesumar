package questao3;

public class Questao3 {
    public static class Pessoa{
        private String nomePessoa;

        public Pessoa(String nomePessoa){
            this.nomePessoa = nomePessoa;
        }


        public String getNome(){
            return nomePessoa;
        }
        public void setNome(String nomePessoa){
            this.nomePessoa = nomePessoa;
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
        public void setCurso(String curso){
            this.curso = curso;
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

        public void setDisciplina(String disciplina){
            this.disciplina = disciplina;
        }


    }

    
        //Método principal de execução do programa
    public static void main(String[] args) {
        Aluno novoAluno = new Aluno ("Cesar Augusto", "Análise e Desenvolvimento de Sistemas");
        Professor novoProfessor = new Professor("Fábio Candido", "Programação Orientada a Objeto");
        System.out.println("Questão 3 -> Herança\n"+
            "Crie uma classe Pessoa com o atributo nome.\n"+
            "Faça Aluno herdar de Pessoa e adicione o atributo curso.\n"+
            "Crie a classe Professor com o atributo disciplina.\n"+
            "No main, crie:\n"+
            "Um objeto Aluno com seus dados\n"+
            "Um objeto Professor com dados fictícios\n"+
            "Exiba todos os atributos de ambos");
        System.out.println("Dados do Aluno: ");
        System.out.println("Nome = "+ novoAluno.getNome());
        System.out.println("Matrícula = "+ novoAluno.getCurso());

        

        System.out.println("Dados do Professor ");
        System.out.println("Nome = "+ novoProfessor.getNome());
        System.out.println("Disciplina = "+ novoProfessor.getDisciplina());

    }
        
      
}

