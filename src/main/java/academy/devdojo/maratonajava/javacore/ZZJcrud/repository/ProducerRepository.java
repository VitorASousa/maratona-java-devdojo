package academy.devdojo.maratonajava.javacore.ZZJcrud.repository;

import academy.devdojo.maratonajava.javacore.ZZJcrud.conn.ConnectionFactory;
import academy.devdojo.maratonajava.javacore.ZZJcrud.domain.Producer;
import lombok.extern.log4j.Log4j2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Log4j2
public class ProducerRepository {

    public static void save(Producer producer){
        log.warn("Saving producer '{}'", producer);
        try(Connection conn = ConnectionFactory.Connection();
            PreparedStatement ps = savePreparedStatement(conn, producer)){
            ps.execute();
        }catch (SQLException e){
            log.error("Error while trying to save producer '{}'", producer.getName(), e);
        }

    }

    private static PreparedStatement savePreparedStatement(Connection conn, Producer producer) throws SQLException {
        String sql = "INSERT INTO `anime_store`.`producer` (`name`) VALUES (?);";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, producer.getName());
        return ps;
    }


    public static List<Producer> findByName(String name){
        log.warn("Find producer by name '{}'", name);
        List<Producer> producers = new ArrayList<>();
        try (Connection conn = ConnectionFactory.Connection();
             PreparedStatement ps = findByNamePreparedStatement(conn, name);
             ResultSet rs = ps.executeQuery()){



            while (rs.next()){
                Producer producer = Producer.builder()
                        .id(rs.getInt("id"))
                        .name(rs.getString("name"))
                        .build();
                producers.add(producer);
            }
        } catch (SQLException e) {
            if (name.isEmpty()) name = "all producers";
            log.error("Error while trying to search producer '{}'", name, e);
        }
        return producers;
    }

    private static PreparedStatement findByNamePreparedStatement(Connection conn, String name) throws SQLException {
        String sql = "SELECT * FROM anime_store.producer where name like ?;";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, String.format("%%%s%%", name));
        return ps;
    }

    public static Optional<Producer> searchById(Integer id){
        log.warn("Find producer by id '{}'", id);
        try(Connection conn = ConnectionFactory.Connection();
            PreparedStatement ps = searchByIdPreparedStatement(conn, id);
            ResultSet rs = ps.executeQuery()) {
            if (!rs.next()) return Optional.empty();
            return Optional.of(Producer.builder()
                    .id(rs.getInt("id"))
                    .name(rs.getString("name"))
                    .build());
        } catch(SQLException e) {
            log.error("Error while trying to search producer '{}'", id, e);
        }
        return Optional.empty();
    }

    private static PreparedStatement searchByIdPreparedStatement(Connection conn, Integer id) throws SQLException {
        String sql = "SELECT * FROM anime_store.producer where id like ?;";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        return ps;
    }

    public static void update(Producer producer){
        log.warn("Updating producer");
        try(Connection conn = ConnectionFactory.Connection();
           PreparedStatement ps = updatePreparedStatement(conn, producer)) {
            ps.execute();
        } catch (SQLException e){
            log.error("Error while trying to update producer '{}'", producer, e);
        }
    }

    private static PreparedStatement updatePreparedStatement(Connection conn, Producer producer) throws SQLException {
        String sql = "UPDATE `anime_store`.`producer` SET `name` = ? WHERE (`id` = ?);";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, producer.getName());
        ps.setInt(2, producer.getId());
        return ps;
    }

    public static void delete(int id){
        log.warn("Delete producer...");
        try (Connection conn = ConnectionFactory.Connection();
             PreparedStatement ps = deletePreparedStatement(conn, id)){
            ps.execute();
            log.warn("Deleted producer '{}' from the database", id);
        }catch (SQLException e){
            log.warn("Error while trying to delete producer '{}'", id, e);
        }
    }

    private static PreparedStatement deletePreparedStatement(Connection conn, int id) throws SQLException {
        String sql = "DELETE FROM `anime_store`.`producer` WHERE (`id` = ?);";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        return ps;
    }


}
