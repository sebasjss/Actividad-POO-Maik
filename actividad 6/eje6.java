import java.util.ArrayList;

public class eje6 {
    public static void main(String[] args) {
        ArrayList<Estudiante2> estudiantes = new ArrayList<>();

        Estudiante2 e1 = new Estudiante2();
        e1.nombre = "Laura";
        e1.jornada = Jornada.TARDE;

        Estudiante2 e2 = new Estudiante2();
        e2.nombre = "Pedro";
        e2.jornada = Jornada.MANANA;

        Estudiante2 e3 = new Estudiante2();
        e3.nombre = "Camila";
        e3.jornada = Jornada.TARDE;

        estudiantes.add(e1);
        estudiantes.add(e2);
        estudiantes.add(e3);

        System.out.println("Estudiantes de la tarde:");
        for (Estudiante2 e : estudiantes) {
            if (e.jornada == Jornada.TARDE) {
                
            }
        }
    }
}