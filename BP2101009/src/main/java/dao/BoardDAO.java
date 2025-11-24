package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import dto.BoardDTO;

public class BoardDAO {

    private Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/mini?serverTimezone=UTC";
        String user = "root";
        String pass = "rhqudwns0011";
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, user, pass);
    }

    // ----------------------------------------
    // 전체 글 개수 (검색 포함)
    // ----------------------------------------
    public int count(String type, String keyword) {

        boolean hasSearch = (type != null && keyword != null && !keyword.trim().equals(""));
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM board");

        if (hasSearch) {
            sql.append(" WHERE ");
            switch (type) {
                case "title":
                    sql.append("title LIKE ?");
                    break;
                case "content":
                    sql.append("content LIKE ?");
                    break;
                case "writer":
                    sql.append("writer LIKE ?");
                    break;
                default:
                    hasSearch = false;
            }
        }

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            if (hasSearch) {
                pstmt.setString(1, "%" + keyword + "%");
            }

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public List<BoardDTO> list(int offset, int size, String type, String keyword) {

        List<BoardDTO> list = new ArrayList<>();

        boolean hasSearch = (type != null && keyword != null && !keyword.trim().equals(""));
        StringBuilder sql = new StringBuilder("SELECT * FROM board");

        if (hasSearch) {
            sql.append(" WHERE ");
            switch (type) {
                case "title":
                    sql.append("title LIKE ?");
                    break;
                case "content":
                    sql.append("content LIKE ?");
                    break;
                case "writer":
                    sql.append("writer LIKE ?");
                    break;
                default:
                    hasSearch = false;
            }
        }

        sql.append(" ORDER BY bno DESC LIMIT ?, ?");

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            int idx = 1;

            if (hasSearch) {
                pstmt.setString(idx++, "%" + keyword + "%");
            }

            pstmt.setInt(idx++, offset);
            pstmt.setInt(idx, size);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(new BoardDTO(
                        rs.getInt("bno"),
                        rs.getString("title"),
                        rs.getString("content"),
                        rs.getString("writer"),
                        rs.getString("regdate")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ----------------------------------------
    // 글 등록
    // ----------------------------------------
    public void write(BoardDTO dto) {
        String sql = "INSERT INTO board (title, content, writer) VALUES (?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dto.getTitle());
            pstmt.setString(2, dto.getContent());
            pstmt.setString(3, dto.getWriter());

            pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ----------------------------------------
    // 글 상세
    // ----------------------------------------
    public BoardDTO view(int bno) {
        String sql = "SELECT * FROM board WHERE bno=?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, bno);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new BoardDTO(
                        rs.getInt("bno"),
                        rs.getString("title"),
                        rs.getString("content"),
                        rs.getString("writer"),
                        rs.getString("regdate")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
