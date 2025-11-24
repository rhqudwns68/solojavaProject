package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.MemberDAO;
import dto.MemberDTO;

@WebServlet("/member")
public class MemberController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private MemberDAO dao = new MemberDAO();
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String cmd = request.getParameter("cmd");

        if (cmd == null || cmd.equals("loginForm")) {
            loginForm(request, response);
        } else if (cmd.equals("joinForm")) {
            joinForm(request, response);
        } else if (cmd.equals("login")) {
            login(request, response);
        } else if (cmd.equals("join")) {
            join(request, response);
        } else if (cmd.equals("logout")) {
            logout(request, response);
        } else if (cmd.equals("mypage")) {
            mypage(request, response);
        }
    }

    private void loginForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/member/login.jsp").forward(request, response);
    }

    private void joinForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/member/join.jsp").forward(request, response);
    }

    private void login(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String id = request.getParameter("id");
        String pw = request.getParameter("pw");

        MemberDTO dto = dao.login(id, pw);

        if (dto == null) {
            request.setAttribute("msg", "로그인 오류 아이디 또는 비밀번호를 확인하세요.");
            request.getRequestDispatcher("/WEB-INF/views/member/login.jsp").forward(request, response);
            return;
        }

        HttpSession session = request.getSession();
        session.setAttribute("loginUser", dto);

        response.sendRedirect(request.getContextPath() + "/index.jsp");
    }

    private void join(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        MemberDTO dto = new MemberDTO();
        dto.setId(request.getParameter("id"));
        dto.setPw(request.getParameter("pw"));
        dto.setName(request.getParameter("name"));
        dto.setEmail(request.getParameter("email"));
        dto.setPhone(request.getParameter("phone"));

        dao.join(dto);

        response.sendRedirect(request.getContextPath() + "/member?cmd=loginForm");
    }

    private void logout(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        HttpSession session = request.getSession();
        session.invalidate();


        response.sendRedirect(request.getContextPath() + "/index.jsp");
    }

    private void mypage(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        MemberDTO user = (MemberDTO) session.getAttribute("loginUser");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/member?cmd=loginForm");
            return;
        }

        request.setAttribute("user", user);
        request.getRequestDispatcher("/WEB-INF/views/member/mypage.jsp").forward(request, response);
    }
}
