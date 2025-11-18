package programa;

import Dominio.Turma;

import java.util.Scanner;

public class turmaTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Turma turma = new Turma("Sala A");

        boolean rodando = true;

        while(rodando) {

                System.out.print("adicione um aluno ou digite (1) para sair: ");
                String nome = sc.nextLine();

                if(nome.equalsIgnoreCase("1")){
                    break;
                }

                else{
                    if(turma.index >= turma.alunos.length){
                        System.out.println("\nA sala esta cheia, não é possivel adicionar mais nenhuma aluno.");

                        rodando = false;
                    }

                        turma.addAlunos(nome);

                }
            }


        turma.imprimeAlunos();
    }
}
