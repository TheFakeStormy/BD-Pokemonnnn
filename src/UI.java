import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class UI {
    public static void Menu(Connection con)throws SQLException {
        Scanner teclado = new Scanner(System.in);
        int opc = 0;
        int id = 0;
        String nombre;
        boolean menu = true;
        do{
            System.out.println("===Menu Centro Pokemon===");
            System.out.println("[1] Ingresar nuevo Pokemon");
            System.out.println("[2] Lista de Pokemones");
            System.out.println("[3] Buscar por ID");
            System.out.println("[4] Buscar por nombre");
            System.out.println("[5] Borrar pokemon");
            System.out.println("[6] Borrar pokemon por nombre");
            System.out.println("[7] Modificar pokemon");
            System.out.println("[8] Borrar pokemon por region");
            System.out.println("[9] Contar por region");
            System.out.println("[10] ");
            System.out.println("[11] Salir");
            opc = teclado.nextInt();
            teclado.nextLine();
            switch(opc){
                case 1:
                    Methods.save(con);
                    break;
                case 2:
                    Methods.getAll(con);
                    break;
                case 3:
                    System.out.println("ingresar la ID del pokemon a encontrar");
                    id = teclado.nextInt();
                    teclado.nextLine();
                    Methods.find(con, id);
                    break;
                case 4:
                    System.out.println("Ingresar el nombre de pokemon");
                    nombre = teclado.nextLine();
                    Methods.findByNombre(con, nombre);
                    break;
                case 5:
                    System.out.println("Ingresar la id de pokemon a borrar");
                    id = teclado.nextInt();
                    teclado.nextLine();
                    Methods.delete(con, id);
                    break;
                case 6:
                    System.out.println("Ingresar el nombre del pokemon a borrar");
                    nombre = teclado.nextLine();
                    Methods.deleteByNombre(con, nombre);
                    break;
                case 7:
                    Methods.update(con);
                    break;
                case 8:
                    System.out.println("seleccionar la region: ");
                    System.out.println("[1] Kanto");
                    System.out.println("[2] Jotho");
                    System.out.println("[3] Hoenn");
                    System.out.println("[4] Sinnoh");
                    System.out.println("[5] Unova");
                    String region = "none";
                    int opc2 = teclado.nextInt();
                    teclado.nextLine();
                    switch(opc2){
                        case 1:
                            region = "Kanto";
                            break;
                        case 2:
                            region = "Jotho";
                            break;
                        case 3:
                            region = "Hoenn";
                            break;
                        case 4:
                            region = "Sinnoh";
                            break;
                        case 5:
                            region = "Unova";
                            break;
                    }
                    Methods.reporteRegion(con, region);
                    break;
                case 9:
                    System.out.println("Saliendo del programa...");
                    menu = false;
                    break;
            }
        }while(menu == true);

    }
}
