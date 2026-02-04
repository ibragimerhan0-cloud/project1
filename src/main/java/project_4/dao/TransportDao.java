package project_4.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import project_4.model.Bus;
import project_4.model.Tram;
import project_4.model.Transport;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class TransportDao {

    private final JdbcTemplate jdbc;

    public TransportDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void createTable() {
        String sql =
                "CREATE TABLE IF NOT EXISTS transport (" +
                        "id SERIAL PRIMARY KEY," +
                        "type VARCHAR(10) NOT NULL," +
                        "route_number VARCHAR(20)," +
                        "capacity INT," +
                        "color VARCHAR(30)" +
                        ");";
        jdbc.execute(sql);
    }

    public List<Transport> findAll() {
        return jdbc.query("SELECT id, type, route_number, capacity, color FROM transport ORDER BY id", mapper);
    }

    public Transport findById(int id) {
        List<Transport> list = jdbc.query(
                "SELECT id, type, route_number, capacity, color FROM transport WHERE id = ?",
                mapper,
                id
        );
        return list.isEmpty() ? null : list.get(0);
    }

    public int insert(Transport t) {
        return jdbc.queryForObject(
                "INSERT INTO transport(type, route_number, capacity, color) VALUES (?, ?, ?, ?) RETURNING id",
                Integer.class,
                t.getType(), t.getRouteNumber(), t.getCapacity(), t.getColor()
        );
    }

    public boolean update(int id, Transport t) {
        int updated = jdbc.update(
                "UPDATE transport SET type=?, route_number=?, capacity=?, color=? WHERE id=?",
                t.getType(), t.getRouteNumber(), t.getCapacity(), t.getColor(), id
        );
        return updated > 0;
    }

    public boolean delete(int id) {
        int deleted = jdbc.update("DELETE FROM transport WHERE id=?", id);
        return deleted > 0;
    }

    private final RowMapper<Transport> mapper = new RowMapper<>() {
        @Override
        public Transport mapRow(ResultSet rs, int rowNum) throws SQLException {
            int id = rs.getInt("id");
            String type = rs.getString("type");
            String route = rs.getString("route_number");
            int capacity = rs.getInt("capacity");
            String color = rs.getString("color");

            if ("Tram".equalsIgnoreCase(type)) {
                return new Tram(id, route, capacity, color);
            }
            return new Bus(id, route, capacity, color);
        }
    };
}
