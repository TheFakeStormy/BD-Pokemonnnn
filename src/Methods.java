import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Methods {
public static void save(Connection con)throws SQLException{
    Scanner teclado = new Scanner (System.in);
    System.out.println("Ingresar el nombre de pokemon");
    String nombre = teclado.nextLine();
    System.out.println("Ingresar el tipo del pokemon");
    String tipo = teclado.nextLine();
    System.out.println("Ingresar el poder de pokemon");
    String poder = teclado.nextLine();
    System.out.println("Ingresar el nivel del pokemon");
    int nivel = teclado.nextInt();
    teclado.nextLine();
    System.out.println("Ingresar la region del pokemon");
    System.out.println("[1] Kanto");
    System.out.println("[2] Jotho");
    System.out.println("[1] Hoenn");
    System.out.println("[1] Sinnoh");
    System.out.println("[1] Unova");
    String region = "none";
    int opc = teclado.nextInt();
    teclado.nextLine();
    switch(opc){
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
    Pokemon pokemon = new Pokemon(nombre, tipo, poder, nivel, region);
    pokemon.add(con);
}

public static void getAll(Connection con)throws SQLException{
    String sql = "SELECT id, nombre, tipo, poder, nivel, region FROM pkmn.Poke ";
    try(PreparedStatement statement = con.prepareStatement(sql);
        ResultSet rs = statement.executeQuery()){
        while(rs.next()){
            int id = rs.getInt("id");
            String nombre = rs.getString("nombre");
            String tipo = rs.getString("tipo");
            String poder = rs.getString("poder");
            int nivel = rs.getInt("nivel");
            String region = rs.getString("region");

            System.out.println("id: "+id+" | nombre: "+nombre+" | tipo: "+tipo+" | poder: "+poder+" | nivel: "+nivel+" | region: "+region);
        }
    }catch (SQLException e){
        System.out.println("Error "+e.getMessage());
    }
}

public static void delete(Connection con, int id)throws SQLException{
String sql = "DELETE FROM pkmn.Poke WHERE id = ? ";
try(PreparedStatement statement = con.prepareStatement(sql);){
    statement.setInt(1, id);
    int Update = statement.executeUpdate();
    if(Update > 0){
        System.out.println("Pokemon borrado con exito");
    }
}catch (SQLException e){
    System.out.println("Error "+e.getMessage());
}
}

public static void deleteByNombre(Connection con, String nombre)throws SQLException{
    String sql = "DELETE FROM pkmn.Poke WHERE nombre = ? ";
    try(PreparedStatement statement = con.prepareStatement(sql);){
        statement.setString(1, nombre);
        int Update = statement.executeUpdate();
        if(Update > 0){
            System.out.println("Pokemon borrado con exito");
        }
    }catch(SQLException e){
        System.out.println("Error "+e.getMessage());
    }

}

public static void update(Connection con)throws SQLException{
Scanner teclado = new Scanner(System.in);
System.out.println("Ingresar nombre del pokemon a modificar");
String nombre = teclado.nextLine();
System.out.println("Ingresar tipo del pokemon");
String ntipo = teclado.nextLine();
System.out.println("Ingresar poder del pokemon");
String npoder = teclado.nextLine();
System.out.println("Ingresar el nivel del pokemon");
int nnivel = teclado.nextInt();
teclado.nextLine();
System.out.println("Ingresar la region del pokemon");
String nregion = teclado.nextLine();
String sql = "UPDATE pkmn.Poke SET tipo = ?, poder = ?, nivel = ?, region = ? WHERE nombre = ? ";
try(PreparedStatement statement = con.prepareStatement(sql);){
    statement.setString(1, ntipo);
    statement.setString(2, npoder);
    statement.setInt(3, nnivel);
    statement.setString(4, nregion);
    statement.setString(5, nombre);
    int Update = statement.executeUpdate();
    if(Update > 0){
        System.out.println("Pokemon modificado con exito");
    }
}catch (SQLException e){
    System.out.println("Error "+e.getMessage());
}
}
public static void findByNombre(Connection con, String nombre)throws SQLException{
    String sql = "SELECT id, nombre, tipo, poder, nivel, region FROM pkmn.Poke WHERE nombre = ?";
    try(PreparedStatement statement = con.prepareStatement(sql);){
        statement.setString(1, nombre);
        try(ResultSet rs = statement.executeQuery()){
            if(rs.next()){
                int gid = rs.getInt("id");
                String gnombre = rs.getString("nombre");
                String gtipo = rs.getString("tipo");
                String gpoder = rs.getString("poder");
                int gnivel = rs.getInt("nivel");
                String gregion = rs.getString("region");
                System.out.println("id: "+gid+" | nombre: "+gnombre+" | tipo: "+gtipo+" | poder: "+gpoder+" | nivel: "+gnivel+" | region: "+gregion);
            }else{
                System.out.println("no se encontro el pokemon");
            }

        }
    }catch (SQLException e){
        System.out.println("Error "+e.getMessage());
    }


}

public static void find(Connection con, int id)throws SQLException{
    String sql = "SELECT nombre, tipo, poder, nivel, region FROM pkmn.Poke WHERE id = ? ";
    try(PreparedStatement statement = con.prepareStatement(sql);){
        statement.setInt(1, id);
            try(ResultSet rs = statement.executeQuery()){
            if(rs.next()){
                String nombre = rs.getString("nombre");
                String tipo = rs.getString("tipo");
                String poder = rs.getString("poder");
                int nivel = rs.getInt("nivel");
                String region = rs.getString("region");
                System.out.println("id: "+id+" | nombre: "+nombre+" | tipo: "+tipo+" | poder: "+poder+" | nivel: "+nivel+" | region: "+region);
            }else {
                System.out.println("no se encontro al pokemon");
            }
        }
    }catch(SQLException e){
        System.out.println("Error "+e.getMessage());
    }

}

public static void reporteRegion(Connection con, String region)throws SQLException{
    String sql = "SELECT id, nombre, tipo, poder, nivel, region FROM pkmn.Poke WHERE region = ? ";
    try(PreparedStatement statement = con.prepareStatement(sql)){
        statement.setString(1, region);
        try(ResultSet rs = statement.executeQuery()){
            if(rs.next()){
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String tipo = rs.getString("tipo");
                String poder = rs.getString("poder");
                int nivel = rs.getInt("nivel");
                String regionn = rs.getString("region");
                System.out.println("id: "+id+" | nombre: "+nombre+" | tipo: "+tipo+" | poder: "+poder+" | nivel: "+nivel+" | region: "+regionn);
            }else{
                System.out.println("no se encontraron pokemones");
            }
        }
    }catch(SQLException e){
        System.out.println("Error "+e.getMessage());
    }

}

public static void Count(Connection con)throws SQLException{
    String sql =
            "SELECT region, COUNT(*) AS cantidad"+
            "FROM pkmn.Poke "+
            "GROUP BY region";
    try(PreparedStatement statement = con.prepareStatement(sql);
    ResultSet rs = statement.executeQuery()){
        while(rs.next()){
            String region = rs.getString("region");
            int cantidad = rs.getInt("cantidad");
            System.out.println("region: "+region+" | cantidad: "+cantidad);

        }
    }
}

}
