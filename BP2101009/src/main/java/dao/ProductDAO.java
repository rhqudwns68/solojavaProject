package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import dto.ProductDTO;

public class ProductDAO {

	private Connection getConnection() throws Exception {
	    String url = "jdbc:mysql://localhost:3306/mini?serverTimezone=UTC";
	    String user = "root";
	    String pass = "rhqudwns0011";

	    Class.forName("com.mysql.cj.jdbc.Driver");
	    return DriverManager.getConnection(url, user, pass);
	}
    // 상품 등록
    public void insert(ProductDTO dto) {
        String sql = "INSERT INTO product (name, price, description, stock) VALUES (?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dto.getName());
            pstmt.setInt(2, dto.getPrice());
            pstmt.setString(3, dto.getDescription());
            pstmt.setInt(4, dto.getStock());
            pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 상품 목록
    public List<ProductDTO> list() {
        List<ProductDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM product ORDER BY pno DESC";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                ProductDTO dto = new ProductDTO(
                    rs.getInt("pno"),
                    rs.getString("name"),
                    rs.getInt("price"),
                    rs.getString("description"),
                    rs.getInt("stock"),
                    rs.getTimestamp("regdate")
                );
                list.add(dto);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 상세조회
    public ProductDTO detail(int pno) {
        String sql = "SELECT * FROM product WHERE pno=?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, pno);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new ProductDTO(
                    rs.getInt("pno"),
                    rs.getString("name"),
                    rs.getInt("price"),
                    rs.getString("description"),
                    rs.getInt("stock"),
                    rs.getTimestamp("regdate")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // 수정
    public void update(ProductDTO dto) {
        String sql = "UPDATE product SET name=?, price=?, description=?, stock=? WHERE pno=?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dto.getName());
            pstmt.setInt(2, dto.getPrice());
            pstmt.setString(3, dto.getDescription());
            pstmt.setInt(4, dto.getStock());
            pstmt.setInt(5, dto.getPno());
            pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 삭제
    public void delete(int pno) {
        String sql = "DELETE FROM product WHERE pno=?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, pno);
            pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
