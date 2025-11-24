package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.ProductDAO;
import dto.ProductDTO;
import model.CartItem;

@WebServlet("/shop")
public class ShopController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ProductDAO productDAO = new ProductDAO();
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String cmd = request.getParameter("cmd");

        if (cmd == null || cmd.equals("productList")) {
            productList(request, response);
        } 
        else if (cmd.equals("productDetail")) {
            productDetail(request, response);
        }
        else if (cmd.equals("addCart")) {
            addCart(request, response);
        }
        else if (cmd.equals("cart")) {
            showCart(request, response);
        }
        else if (cmd.equals("deleteCart")) {
            deleteCart(request, response);
        }
    }

    // ----------------------------------------
    // 상품 목록
    // ----------------------------------------
    private void productList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<ProductDTO> list = productDAO.list();
        request.setAttribute("list", list);

        request.getRequestDispatcher("/WEB-INF/views/product/productList.jsp").forward(request, response);
    }

    // ----------------------------------------
    // 상품 상세
    // ----------------------------------------
    private void productDetail(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int pno = Integer.parseInt(request.getParameter("pno"));
        ProductDTO dto = productDAO.detail(pno);

        request.setAttribute("dto", dto);

        request.getRequestDispatcher("/WEB-INF/views/product/productDetail.jsp").forward(request, response);
    }

    // ----------------------------------------
    // 장바구니 담기
    // ----------------------------------------
    private void addCart(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int pno = Integer.parseInt(request.getParameter("pno"));
        int qty = Integer.parseInt(request.getParameter("qty"));

        ProductDTO dto = productDAO.detail(pno);

        HttpSession session = request.getSession();
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<CartItem>();
        }

        // 동일 상품 체크 후 수량 증가
        boolean exists = false;
        for (CartItem item : cart) {
            if (item.getPno() == dto.getPno()) {
                item.setQty(item.getQty() + qty);
                exists = true;
                break;
            }
        }

        // 없으면 새로 추가
        if (!exists) {
            cart.add(new CartItem(dto.getPno(), dto.getName(), dto.getPrice(), qty));
        }

        session.setAttribute("cart", cart);

        response.sendRedirect("shop?cmd=cart");
    }

    // ----------------------------------------
    // 장바구니 보기
    // ----------------------------------------
    private void showCart(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<CartItem>();
            session.setAttribute("cart", cart);
        }

        request.setAttribute("cart", cart);
        request.getRequestDispatcher("/WEB-INF/views/shop/cart.jsp").forward(request, response);
    }

    // ----------------------------------------
    // 장바구니 삭제
    // ----------------------------------------
    private void deleteCart(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int index = Integer.parseInt(request.getParameter("index"));

        HttpSession session = request.getSession();
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (cart != null && index >= 0 && index < cart.size()) {
            cart.remove(index);
        }

        session.setAttribute("cart", cart);

        response.sendRedirect("shop?cmd=cart");
    }
}
