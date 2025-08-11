import entities.Bootcamp;
import entities.Curso;
import entities.Dev;
import entities.Mentoria;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Curso cursoJava = new Curso();
        cursoJava.setTitulo("Curso Java");
        cursoJava.setDescricao("Descrição curso Java");
        cursoJava.setCargaHoraria(8);

        Mentoria mentoriaJava = new Mentoria();
        mentoriaJava.setTitulo("Mentoria Java");
        mentoriaJava.setDescricao("Descrição mentoria Java");
        mentoriaJava.setData(LocalDate.now());

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java Developer GFT");
        bootcamp.setDescricao("Bootcamp voltado para o estudo de Java e AWS");
        bootcamp.getConteudos().add(cursoJava);
        bootcamp.getConteudos().add(mentoriaJava);

        Dev devLiedson = new Dev();
        devLiedson.setNome("Francisco Liédson Bonfim Barros");
        devLiedson.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos matriculados: " + devLiedson.getConteudosInscritos().size());

        devLiedson.progredir();
        System.out.println("Conteúdos finalizados: " + devLiedson.getConteudosConcluidos().size());
        System.out.println("XP: " + devLiedson.calcularTotalXp());
    }
}
