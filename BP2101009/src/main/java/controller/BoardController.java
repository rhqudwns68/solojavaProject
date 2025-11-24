package controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.BoardDAO;
import dto.BoardDTO;
import dto.MemberDTO;

@WebServlet("/board")
public class BoardController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    BoardDAO dao = new BoardDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String cmd = req.getParameter("cmd");

        if ("write".equals(cmd)) {
            write(req, resp);
        } else {
            doGet(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String cmd = req.getParameter("cmd");

        if (cmd == null || cmd.equals("list")) {
            list(req, resp);
        } else if (cmd.equals("writeForm")) {
            writeForm(req, resp);
        } else if (cmd.equals("write")) {
            write(req, resp);
        } else if (cmd.equals("view")) {
            view(req, resp);
        }
    }

    // ---------------------------
    // 목록 + 페이징 + 검색
    // ---------------------------
    private void list(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String pageParam = req.getParameter("page");
        int page = 1;
        if (pageParam != null) {
            try {
                page = Integer.parseInt(pageParam);
            } catch (Exception e) {
                page = 1;
            }
        }

        int pageSize = 10;

        // 검색
        String type = req.getParameter("type");
        String keyword = req.getParameter("keyword");

        if (keyword != null) keyword = keyword.trim();
        if (keyword == null || keyword.equals("")) {
            type = null;
            keyword = null;
        }

        // 전체 글 수
        int totalCount = dao.count(type, keyword);
        int totalPage = (int) Math.ceil(totalCount / (double) pageSize);
        if (totalPage < 1) totalPage = 1;

        if (page < 1) page = 1;
        if (page > totalPage) page = totalPage;

        int offset = (page - 1) * pageSize;

        java.util.List<BoardDTO> list = dao.list(offset, pageSize, type, keyword);

        req.setAttribute("list", list);
        req.setAttribute("page", page);
        req.setAttribute("totalPage", totalPage);
        req.setAttribute("type", type);
        req.setAttribute("keyword", keyword);
        req.setAttribute("totalCount", totalCount);

        req.getRequestDispatcher("/WEB-INF/views/board/list.jsp").forward(req, resp);
    }

    // ---------------------------
    // 글쓰기 폼
    // ---------------------------
    private void writeForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        MemberDTO user = (MemberDTO) session.getAttribute("loginUser");

        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/member?cmd=loginForm");
            return;
        }

        req.getRequestDispatcher("/WEB-INF/views/board/write.jsp").forward(req, resp);
    }

    // ---------------------------
    // 글 저장
    // ---------------------------
    private void write(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession();
        MemberDTO user = (MemberDTO) session.getAttribute("loginUser");

        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/member?cmd=loginForm");
            return;
        }

        BoardDTO dto = new BoardDTO();
        dto.setTitle(req.getParameter("title"));
        dto.setContent(req.getParameter("content"));
        dto.setWriter(user.getId());  // 작성자 = 로그인한 ID

        dao.write(dto);

        resp.sendRedirect(req.getContextPath() + "/board?cmd=list");
    }

    // ---------------------------
    // 글 상세
    // ---------------------------
    private void view(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int no = Integer.parseInt(req.getParameter("no"));
        BoardDTO dto = dao.view(no);

        req.setAttribute("dto", dto);
        req.getRequestDispatcher("/WEB-INF/views/board/view.jsp").forward(req, resp);
    }
}
