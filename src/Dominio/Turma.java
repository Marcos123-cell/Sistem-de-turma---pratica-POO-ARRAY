package Dominio;

public class Turma {
    public String nome;
    public String[] alunos = new String[3];
    public int index = 0;

    public Turma(String nome) {
        this.nome = nome;
    }

    public void addAlunos(String nomeAluno){
        if(index < alunos.length){
            alunos[index] = nomeAluno;
            index++;
        }

    }

    public void imprimeAlunos(){
        System.out.println("\nAlunos da " + nome + ":");
        for(String a : alunos){
            System.out.println(a);
        }
    }
}
