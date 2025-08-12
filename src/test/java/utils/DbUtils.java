package utils;

import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

/**
 * Utility class for DB operations using Spring JdbcTemplate.
 * Supports read and write (insert/update/delete) operations.
 */
public class DbUtils {

    private static final Logger logger = LoggerFactory.getLogger(DbUtils.class);

    private final JdbcTemplate jdbc;

    public DbUtils(Map<String, Object> config) {
        String url = (String) config.get("url");
        String username = (String) config.get("username");
        String password = (String) config.get("password");
        String driver = (String) config.get("driverClassName");

        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName(driver);
        dataSource.setUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        this.jdbc = new JdbcTemplate(dataSource);
        logger.info("Initialized JDBC template for URL: {}", url);
    }

    // Read a single value (e.g., count(*), max(id))
    public Object readValue(String query) {
        return jdbc.queryForObject(query, Object.class);
    }

    // Read a single row
    public Map<String, Object> readRow(String query) {
        return jdbc.queryForMap(query);
    }

    // Read multiple rows
    public List<Map<String, Object>> readRows(String query) {
        return jdbc.queryForList(query);
    }

    // Insert, Update, or Delete
    public int insertOrUpdate(String query) {
        return jdbc.update(query);
    }
}
