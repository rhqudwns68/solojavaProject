package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import dto.FileDTO;

public class FileDAO {

	private Connection getConnection() throws Exception {
	    String url = "jdbc:mysql://localhost:3306/mini?serverTimezone=UTC";
	    String user = "root";
	    String pass = "rhqudwns0011";

	    Class.forName("com.mysql.cj.jdbc.Driver");
	    return DriverManager.getConnection(url, user, pass);
	}


    // 파일 저장
    public void insert(FileDTO dto) {
        String sql = "INSERT INTO fileupload (orgName, savedName, fileSize) VALUES (?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dto.getOrgName());
            pstmt.setString(2, dto.getSavedName());
            pstmt.setLong(3, dto.getFileSize());
            pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 파일 목록
    public List<FileDTO> list() {
        List<FileDTO> list = new ArrayList<>();

        String sql = "SELECT * FROM fileupload ORDER BY fno DESC";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                FileDTO dto = new FileDTO(
                    rs.getInt("fno"),
                    rs.getString("orgName"),
                    rs.getString("savedName"),
                    rs.getLong("fileSize"),
                    rs.getTimestamp("regdate")
                );
                list.add(dto);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 파일 상세
    public FileDTO detail(int fno) {
        String sql = "SELECT * FROM fileupload WHERE fno=?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, fno);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new FileDTO(
                    rs.getInt("fno"),
                    rs.getString("orgName"),
                    rs.getString("savedName"),
                    rs.getLong("fileSize"),
                    rs.getTimestamp("regdate")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // 파일 삭제
    public void delete(int fno) {
        String sql = "DELETE FROM fileupload WHERE fno=?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, fno);
            pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
