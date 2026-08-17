import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Pokemon {
    private String nombre;
    private String tipo;
    private String region;
    private int nivel;
    private String poder;

    Pokemon(String nombre, String tipo, String region, int nivel, String poder) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.region = region;
        this.nivel = nivel;
        this.poder = poder;
    }

    public void add(Connection con)throws SQLException {
        String sql =
                "IF NOT EXISTS (SELECT 1 FROM pkmn.Poke WHERE nombre = ?) "+
                "BEGIN "+
                "INSERT INTO pkmn.Poke (nombre, tipo, poder, nivel, region) "+
                "VALUES (?, ?, ?, ?, ?) "+
                "END";
        try( PreparedStatement statement = con.prepareStatement(sql);){
            statement.setString(1, this.nombre);

            statement.setString(2, this.nombre);
            statement.setString(3, this.tipo);
            statement.setString(4, this.poder);
            statement.setInt(5, this.nivel);
            statement.setString(6, this.region);

            int Update = statement.executeUpdate();
            if(Update>0){
                System.out.println("Pokemon registrado correctamente!");
            }else {
                System.out.println("Error al registrar");
            }
        }catch(SQLException e){
            System.out.println("Error "+e.getMessage());
        }

    }
}
