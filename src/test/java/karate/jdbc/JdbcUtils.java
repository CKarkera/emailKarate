//package karate.jdbc;
//import java.sql.*;
//import java.util.*;
//
//public class JdbcUtils {
//
//    public static JdbcUtils connect(String url, Map<String, Object> config) {
//        try {
//            String user = (String) config.get("user");
//            String password = (String) config.get("password");
//            Connection conn = DriverManager.getConnection(url, user, password);
//            return new JdbcUtils(conn);
//        } catch (Exception e) {
//            throw new RuntimeException("DB connection failed: " + e.getMessage(), e);
//        }
//    }
//
//    private final Connection connection;
//
//    public JdbcUtils(Connection connection) {
//        this.connection = connection;
//    }
//
//    public List<Map<String, Object>> read(String query, List<Object> params) {
//        try (PreparedStatement ps = connection.prepareStatement(query)) {
//            for (int i = 0; i < params.size(); i++) {
//                ps.setObject(i + 1, params.get(i));
//            }
//            try (ResultSet rs = ps.executeQuery()) {
//                List<Map<String, Object>> result = new ArrayList<>();
//                ResultSetMetaData md = rs.getMetaData();
//                int columns = md.getColumnCount();
//                while (rs.next()) {
//                    Map<String, Object> row = new HashMap<>();
//                    for (int i = 1; i <= columns; ++i) {
//                        row.put(md.getColumnLabel(i), rs.getObject(i));
//                    }
//                    result.add(row);
//                }
//                return result;
//            }
//        } catch (SQLException e) {
//            throw new RuntimeException("Query failed: " + e.getMessage(), e);
//        }
//    }
//}
//
