package academy.devdojo.maratonajava.javacore.ZZJcrud.repository;

import academy.devdojo.maratonajava.javacore.ZZJcrud.conn.ConnectionFactory;
import academy.devdojo.maratonajava.javacore.ZZJcrud.domain.Anime;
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
public class AnimeRepository {

    public static void save(Anime anime) {
        log.warn("Saving Anime '{}'", anime);
        try (Connection conn = ConnectionFactory.Connection();
             PreparedStatement ps = savePreparedStatement(conn, anime)) {
            ps.execute();
        } catch (SQLException e) {
            log.error("Error while trying to save Anime '{}'", anime.getName(), e);
        }

    }

    private static PreparedStatement savePreparedStatement(Connection conn, Anime anime) throws SQLException {
        String sql = "INSERT INTO `anime_store`.`anime` (`name`, `episodes`, `producer_id`) VALUES (?, ?, ?);";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, anime.getName());
        ps.setInt(2, anime.getEpisodes());
        ps.setInt(3, anime.getProducer().getId());
        return ps;
    }


    public static List<Anime> findByName(String name) {
        log.warn("Find Anime by name '{}'", name);
        List<Anime> animes = new ArrayList<>();
        try (Connection conn = ConnectionFactory.Connection();
             PreparedStatement ps = findByNamePreparedStatement(conn, name);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producer producer = Producer.builder()
                        .name(rs.getString("producer_name"))
                        .id(rs.getInt("producer_id"))
                        .build();
                Anime anime = Anime.builder()
                        .id(rs.getInt("id"))
                        .name(rs.getString("name"))
                        .episodes(rs.getInt("episodes"))
                        .producer(producer)
                        .build();
                animes.add(anime);
            }
        } catch (SQLException e) {
            if (name.isEmpty()) name = "all animes";
            log.error("Error while trying to search Anime '{}'", name, e);
        }
        return animes;
    }

    private static PreparedStatement findByNamePreparedStatement(Connection conn, String name) throws SQLException {
        String sql = """
                SELECT a.id, a.name, a.episodes, a.producer_id, p.name AS 'producer_name' FROM anime_store.anime a INNER JOIN 
                anime_store.producer p 
                ON a.producer_id = p.id WHERE a.name LIKE ?;
                """;
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, String.format("%%%s%%", name));
        return ps;
    }

    public static Optional<Anime> searchById(Integer id) {
        log.warn("Find Anime by id '{}'", id);
        try (Connection conn = ConnectionFactory.Connection();
             PreparedStatement ps = searchByIdPreparedStatement(conn, id);
             ResultSet rs = ps.executeQuery()) {
            if (!rs.next()) return Optional.empty();

            Producer producer = Producer.builder()
                    .name(rs.getString("producer_name"))
                    .id(rs.getInt("producer_id"))
                    .build();
            Anime anime = Anime.builder()
                    .id(rs.getInt("id"))
                    .name(rs.getString("name"))
                    .episodes(rs.getInt("episodes"))
                    .producer(producer)
                    .build();

            return Optional.of(anime);
        } catch (SQLException e) {
            log.error("Error while trying to search Anime '{}'", id, e);
        }
        return Optional.empty();
    }

    private static PreparedStatement searchByIdPreparedStatement(Connection conn, Integer id) throws SQLException {
        String sql = """
                SELECT a.id, a.name, a.episodes, a.producer_id, p.name AS 'producer_name' FROM anime_store.anime a INNER JOIN 
                anime_store.producer p 
                ON a.producer_id = p.id WHERE a.id = ?;
                """;
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        return ps;
    }

    public static void update(Anime anime) {
        log.warn("Updating Anime");
        try (Connection conn = ConnectionFactory.Connection();
             PreparedStatement ps = updatePreparedStatement(conn, anime)) {
            ps.execute();
        } catch (SQLException e) {
            log.error("Error while trying to update anime '{}'", anime, e);
        }
    }

    private static PreparedStatement updatePreparedStatement(Connection conn, Anime anime) throws SQLException {
        String sql = "UPDATE `anime_store`.`anime` SET `name` = ?, `episodes` = ?, `producer_id` = ? WHERE (`id` = ?);";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, anime.getName());
        ps.setInt(2, anime.getEpisodes());
        ps.setInt(3, anime.getProducer().getId());
        ps.setInt(4, anime.getId());
        return ps;
    }

    public static void delete(int id) {
        log.warn("Delete Anime...");
        try (Connection conn = ConnectionFactory.Connection();
             PreparedStatement ps = deletePreparedStatement(conn, id)) {
            ps.execute();
            log.warn("Deleted Anime '{}' from the database", id);
        } catch (SQLException e) {
            log.warn("Error while trying to delete Anime '{}'", id, e);
        }
    }

    private static PreparedStatement deletePreparedStatement(Connection conn, int id) throws SQLException {
        String sql = "DELETE FROM `anime_store`.`anime` WHERE (`id` = ?);";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        return ps;
    }


}
