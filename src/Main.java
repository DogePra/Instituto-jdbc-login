import Modelos.Nota;
import Modelos.Usuario;
import dao.AsignaturaDAO;
import dao.EstudianteDAO;
import dao.NotaDAO;
import dao.UsuarioDAO;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        String opcion = "";

        while (!opcion.equals("2")) {
            System.out.println("1. Iniciar sesion | 2. Salir");
            System.out.print("Opcion: ");
            opcion = teclado.nextLine();
            switch (opcion) {
                case "1":
                    System.out.print("Usuario: ");
                    String usuario = teclado.nextLine();
                    System.out.print("Contrasena: ");
                    String contrasena = teclado.nextLine();
                    try {
                        Usuario user = usuarioDAO.login(usuario, contrasena);
                        if (user == null) {
                            System.out.println("Credenciales incorrectas");
                        } else {
                            if (user.getPerfil().equals("ESTUDIANTE")) {
                                menuEstudiante(teclado, user);
                            } else if (user.getPerfil().equals("PROFESOR")) {
                                menuProfesor(teclado, user);
                            }
                        }
                    } catch (SQLException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "2":
                    System.out.println("Saliendo");
                    break;
                default:
                    System.out.println("Opcion incorrecta");
            }
        }
        teclado.close();
    }

    public static void menuEstudiante(Scanner teclado, Usuario usuario) {
        NotaDAO notaDAO = new NotaDAO();
        String opcion = "";
        while (!opcion.equals("2")) {
            System.out.println("1. Mis notas | 2. Cerrar sesion");
            System.out.print("Opcion: ");
            opcion = teclado.nextLine();
            switch (opcion) {
                case "1":
                    try {
                        notaDAO.consultarMisNotas(usuario);
                    } catch (SQLException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "2":
                    System.out.println("Sesion cerrada");
                    break;
                default:
                    System.out.println("Opcion incorrecta");
            }
        }
    }

    public static void menuProfesor(Scanner teclado, Usuario usuario) {
        EstudianteDAO estudianteDAO = new EstudianteDAO();
        AsignaturaDAO asignaturaDAO = new AsignaturaDAO();
        NotaDAO notaDAO = new NotaDAO();
        String opcion = "";
        while (!opcion.equals("5")) {
            System.out.println("1. Estudiantes | 2. Asignaturas | 3. Registrar nota | 4. Ver notas | 5. Salir");
            System.out.print("Opcion: ");
            opcion = teclado.nextLine();
            switch (opcion) {
                case "1":
                    estudianteDAO.consultarEstudiantes();
                    break;
                case "2":
                    asignaturaDAO.consultarAsignaturas();
                    break;
                case "3":
                    try {
                        estudianteDAO.consultarEstudiantes();
                        System.out.print("ID estudiante: ");
                        String textoEstudiante = teclado.nextLine();
                        int idEstudiante = Integer.parseInt(textoEstudiante);

                        asignaturaDAO.consultarAsignaturas();
                        System.out.print("ID asignatura: ");
                        String textoAsignatura = teclado.nextLine();
                        int idAsignatura = Integer.parseInt(textoAsignatura);

                        System.out.print("Nota (usar punto decimal): ");
                        String textoNota = teclado.nextLine();
                        double calificacion = Double.parseDouble(textoNota);

                        Nota nota = new Nota(idEstudiante, idAsignatura, calificacion);
                        notaDAO.insertarNota(nota, usuario);
                    } catch (NumberFormatException e) {
                        System.out.println("Ingrese un numero valido");
                    } catch (SQLException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "4":
                    try {
                        notaDAO.consultarTodasNotas(usuario);
                    } catch (SQLException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "5":
                    System.out.println("Sesion cerrada");
                    break;
                default:
                    System.out.println("Opcion incorrecta");
            }
        }
    }
}
