package questao1;

public class Questao1 {
    // Criando classe Aluno
    public static class Aluno{
        String nome;
        int matricula;
        //Método para inicializar os atributos
        public Aluno(String nome, int matricula){
            this.nome = nome;
            this.matricula = matricula;
        }

        //Método principal de execução do programa
    public static void main(String[] args) {
        Aluno novoAluno = new Aluno ("Cesar Augusto", 242470185);
        //impressão dos dados
        System.out.println("Questão 1 -> Classe e Objeto\n"+
                        " Crie uma classe Aluno com os atributos nome e matrícula.\n" + 
                        " No método main, crie um objeto Aluno com seus próprios dados e exiba no console:\r\n" + 
                        "Nome: seu nome\r\n" + 
                        "Matrícula: número de matrícula fictício\r\n");
        System.out.println("Nome = "+ novoAluno.nome);
        System.out.println("Matrícula = "+ novoAluno.matricula);

    }
        
    }    
    
    }
