package controller;

import java.io.File;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import dao.FileDAO;
import dto.FileDTO;

@WebServlet("/upload")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,   // 2MB (선택)
    maxFileSize = 1024 * 1024 * 20,        // 20MB
    maxRequestSize = 1024 * 1024 * 30      // 30MB
)
public class UploadController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String uploadPath = request.getServletContext().getRealPath("/upload");

        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        Part filePart = request.getPart("uploadFile");
        String orgName = filePart.getSubmittedFileName();

        // 파일 선택 안함 방어 코드
        if (orgName == null || orgName.trim().equals("")) {
            response.sendRedirect(request.getContextPath() + "/upload?cmd=form");
            return;
        }

        // 저장 파일명 (중복 방지)
        String savedName = System.currentTimeMillis() + "_" + orgName;

        // 실제 파일 저장
        filePart.write(uploadPath + File.separator + savedName);

        // DB 저장
        FileDTO dto = new FileDTO();
        dto.setOrgName(orgName);
        dto.setSavedName(savedName);
        dto.setFileSize(filePart.getSize());

        FileDAO dao = new FileDAO();
        dao.insert(dto);

        response.sendRedirect(request.getContextPath() + "/upload?cmd=list");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String cmd = request.getParameter("cmd");

        if (cmd == null || cmd.equals("form")) {
            request.getRequestDispatcher("/WEB-INF/views/upload/uploadForm.jsp").forward(request, response);
        }
        else if (cmd.equals("list")) {
            FileDAO dao = new FileDAO();
            request.setAttribute("list", dao.list());
            request.getRequestDispatcher("/WEB-INF/views/upload/uploadList.jsp").forward(request, response);
        }
    }
}
