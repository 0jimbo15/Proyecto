import java.sql.*;
import java.util.Scanner;

public class proyecto {

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    // CONEXIÓN
    public static void conectar() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/BDNotas",
                    "root",
                    ""
            );

            System.out.println("Conexión exitosa");

        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }

    // INGRESAR ALUMNO
    public static void ingresarAlumno() {

        try {

            System.out.print("Carnet: ");
            String carnet = sc.next();

            sc.nextLine();

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Sección: ");
            String seccion = sc.nextLine();

            System.out.print("Curso: ");
            String curso = sc.nextLine();

            String sql = "INSERT INTO alumnos VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, carnet);
            ps.setString(2, nombre);
            ps.setString(3, seccion);
            ps.setString(4, curso);

            ps.executeUpdate();

            System.out.println("Alumno ingresado correctamente");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // INGRESAR NOTAS
    public static void ingresarNotas() {

        try {

            System.out.print("Carnet del alumno: ");
            String carnet = sc.next();

            System.out.print("Nota 1: ");
            double n1 = sc.nextDouble();

            System.out.print("Nota 2: ");
            double n2 = sc.nextDouble();

            System.out.print("Nota 3: ");
            double n3 = sc.nextDouble();

            double promedio = (n1 + n2 + n3) / 3;

            String sql = "INSERT INTO notas(carnet, nota1, nota2, nota3, promedio) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, carnet);
            ps.setDouble(2, n1);
            ps.setDouble(3, n2);
            ps.setDouble(4, n3);
            ps.setDouble(5, promedio);

            ps.executeUpdate();

            System.out.println("Notas ingresadas correctamente");
            System.out.println("Promedio: " + promedio);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ELIMINAR ALUMNO
    public static void eliminarAlumno() {

        try {

            System.out.print("Carnet del alumno a eliminar: ");
            String carnet = sc.next();

            String sql1 = "DELETE FROM notas WHERE carnet = ?";
            PreparedStatement ps1 = con.prepareStatement(sql1);
            ps1.setString(1, carnet);
            ps1.executeUpdate();

            String sql2 = "DELETE FROM alumnos WHERE carnet = ?";
            PreparedStatement ps2 = con.prepareStatement(sql2);

            ps2.setString(1, carnet);

            int fila = ps2.executeUpdate();

            if (fila > 0) {
                System.out.println("Alumno eliminado");
            } else {
                System.out.println("Alumno no encontrado");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ACTUALIZAR DATOS
    public static void actualizarAlumno() {

        try {

            System.out.print("Carnet del alumno: ");
            String carnet = sc.next();

            sc.nextLine();

            System.out.print("Nuevo nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Nueva sección: ");
            String seccion = sc.nextLine();

            System.out.print("Nuevo curso: ");
            String curso = sc.nextLine();

            String sql = "UPDATE alumnos SET nombre=?, seccion=?, curso=? WHERE carnet=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setString(2, seccion);
            ps.setString(3, curso);
            ps.setString(4, carnet);

            int fila = ps.executeUpdate();

            if (fila > 0) {
                System.out.println("Datos actualizados");
            } else {
                System.out.println("Alumno no encontrado");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ACTUALIZAR NOTAS
    public static void actualizarNotas() {

        try {

            System.out.print("Carnet del alumno: ");
            String carnet = sc.next();

            System.out.print("Nueva nota 1: ");
            double n1 = sc.nextDouble();

            System.out.print("Nueva nota 2: ");
            double n2 = sc.nextDouble();

            System.out.print("Nueva nota 3: ");
            double n3 = sc.nextDouble();

            double promedio = (n1 + n2 + n3) / 3;

            String sql = "UPDATE notas SET nota1=?, nota2=?, nota3=?, promedio=? WHERE carnet=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, n1);
            ps.setDouble(2, n2);
            ps.setDouble(3, n3);
            ps.setDouble(4, promedio);
            ps.setString(5, carnet);

            int fila = ps.executeUpdate();

            if (fila > 0) {
                System.out.println("Notas actualizadas");
            } else {
                System.out.println("Alumno no encontrado");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // BUSCAR POR CARNET
    public static void buscarPorCarnet() {

        try {

            System.out.print("Ingrese carnet: ");
            String carnet = sc.next();

            String sql = """
                    SELECT alumnos.*, notas.*
                    FROM alumnos
                    LEFT JOIN notas
                    ON alumnos.carnet = notas.carnet
                    WHERE alumnos.carnet = ?
                    """;

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, carnet);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n===== ALUMNO =====");
                System.out.println("Carnet: " + rs.getString("carnet"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Sección: " + rs.getString("seccion"));
                System.out.println("Curso: " + rs.getString("curso"));

                System.out.println("Nota 1: " + rs.getDouble("nota1"));
                System.out.println("Nota 2: " + rs.getDouble("nota2"));
                System.out.println("Nota 3: " + rs.getDouble("nota3"));
                System.out.println("Promedio: " + rs.getDouble("promedio"));

            } else {
                System.out.println("Alumno no encontrado");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // BUSCAR POR NOMBRE
    public static void buscarPorNombre() {

        try {

            sc.nextLine();

            System.out.print("Ingrese nombre: ");
            String nombre = sc.nextLine();

            String sql = """
                    SELECT * FROM alumnos
                    WHERE nombre LIKE ?
                    """;

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + nombre + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("------------------");
                System.out.println("Carnet: " + rs.getString("carnet"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Sección: " + rs.getString("seccion"));
                System.out.println("Curso: " + rs.getString("curso"));
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // OBTENER PROMEDIOS
    public static void obtenerPromedios() {

        try {

            String sql = """
                    SELECT alumnos.nombre, notas.promedio
                    FROM alumnos
                    INNER JOIN notas
                    ON alumnos.carnet = notas.carnet
                    """;

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n===== PROMEDIOS =====");

            while (rs.next()) {

                System.out.println(
                        rs.getString("nombre")
                                + " -> "
                                + rs.getDouble("promedio")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // LISTAR ALUMNOS
    public static void listarAlumnos() {

        try {

            String sql = """
                    SELECT alumnos.*, notas.promedio
                    FROM alumnos
                    LEFT JOIN notas
                    ON alumnos.carnet = notas.carnet
                    """;

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n===== LISTA DE ALUMNOS =====");

            while (rs.next()) {

                System.out.println("----------------------------");
                System.out.println("Carnet: " + rs.getString("carnet"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Sección: " + rs.getString("seccion"));
                System.out.println("Curso: " + rs.getString("curso"));
                System.out.println("Promedio: " + rs.getDouble("promedio"));
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // MAIN
    public static void main(String[] args) {

        conectar();

        int opcion;

        do {

            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Ingreso de Alumnos");
            System.out.println("2. Ingreso de Notas");
            System.out.println("3. Eliminar Alumnos");
            System.out.println("4. Actualizar datos y notas");
            System.out.println("5. Buscar alumnos");
            System.out.println("6. Obtener Promedios");
            System.out.println("7. Listar Alumnos");
            System.out.println("8. Salir");

            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    ingresarAlumno();
                    break;

                case 2:
                    ingresarNotas();
                    break;

                case 3:
                    eliminarAlumno();
                    break;

                case 4:

                    int sub;

                    System.out.println("\n1. Actualizar datos");
                    System.out.println("2. Actualizar notas");

                    System.out.print("Seleccione: ");
                    sub = sc.nextInt();

                    if (sub == 1) {
                        actualizarAlumno();
                    } else if (sub == 2) {
                        actualizarNotas();
                    }

                    break;

                case 5:

                    int buscar;

                    System.out.println("\n1. Buscar por carnet");
                    System.out.println("2. Buscar por nombre");

                    System.out.print("Seleccione: ");
                    buscar = sc.nextInt();

                    if (buscar == 1) {
                        buscarPorCarnet();
                    } else if (buscar == 2) {
                        buscarPorNombre();
                    }

                    break;

                case 6:
                    obtenerPromedios();
                    break;

                case 7:
                    listarAlumnos();
                    break;

                case 8:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 8);
    }
}