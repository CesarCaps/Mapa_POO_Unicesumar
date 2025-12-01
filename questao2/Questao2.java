package questao2;

public class Questao2 {
    // Criando classe Aluno
    public static class Aluno{
        private String nome;
        private int matricula;

        //Método para inicializar os atributos
        public Aluno(String nome, int matricula){
            this.nome = nome;
            this.matricula = matricula;
        }
        //Métodos de acesso aos dados
        public String getNome(){
            return nome;
        }
        public int getMatricula(){
            return matricula;
        }

        //Métodos de modificação de dados
        public void setNome(String novoAluno){
            this.nome = novoAluno;
        }
        public void setMatricula(int novaMatricula){
            this.matricula = novaMatricula;
        }

        //Método principal de execução do programa
    public static void main(String[] args) {
        Aluno novoAluno = new Aluno ("Cesar Augusto", 242470185);

        System.out.println("Questão 2 -> Encapsulamento\n"+
                            "Modifique a classe Aluno para que os atributos sejam privados.\n"+
	                        "Crie getters e setters para acessar e alterar os dados.\n"+
	                        "No main, altere, por exemplo, seu nome usando o setter e exiba novamente usando o getter.");
        System.out.println("Dados atuais");
        System.out.println("Nome = "+ novoAluno.getNome());
        System.out.println("Matrícula = "+ novoAluno.getMatricula());

        //Modificando cadastro
        novoAluno.setNome("Cesar Augusto Pereira da Silva");

        System.out.println("Dados atualizados ");
        System.out.println("Nome = "+ novoAluno.getNome());
        System.out.println("Matrícula = "+ novoAluno.getMatricula());

    }
        
    }    
    
    }
