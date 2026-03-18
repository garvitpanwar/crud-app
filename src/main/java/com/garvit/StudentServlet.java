package com.garvit;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.*;
public class StudentServlet extends HttpServlet {
    private static final List<String[]> students = Collections.synchronizedList(new ArrayList<>());
    private static int nextId = 4;
    static {
        students.add(new String[]{"1","Garvit","Delhi"});
        students.add(new String[]{"2","Haresh","Mumbai"});
        students.add(new String[]{"3","Rahul","Pune"});
    }
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            students.removeIf(s -> s[0].equals(req.getParameter("id")));
            res.sendRedirect(req.getContextPath()+"/students"); return;
        }
        if ("edit".equals(action)) {
            String[] st = students.stream().filter(s->s[0].equals(req.getParameter("id"))).findFirst().orElse(null);
            if (st!=null) {
                out.println("<html><body style='font-family:Arial;margin:40px'><h2>Edit Student</h2>");
                out.println("<form method='post' action='"+req.getContextPath()+"/students'>");
                out.println("<input type='hidden' name='action' value='update'>");
                out.println("<input type='hidden' name='id' value='"+st[0]+"'>");
                out.println("Name: <input name='name' value='"+st[1]+"'><br><br>");
                out.println("City: <input name='city' value='"+st[2]+"'><br><br>");
                out.println("<button type='submit' style='background:#f39c12;color:white;padding:8px 16px;border:none;border-radius:4px'>Update</button>");
                out.println("<a href='"+req.getContextPath()+"/students'> Cancel</a>");
                out.println("</form></body></html>");
            } return;
        }
        out.println("<html><body style='font-family:Arial;margin:40px'>");
        out.println("<h1>Student CRUD</h1><p>Port: "+req.getServerPort()+"</p>");
        out.println("<form method='post' action='"+req.getContextPath()+"/students'>");
        out.println("<input name='name' placeholder='Name'> <input name='city' placeholder='City'>");
        out.println("<input type='hidden' name='action' value='add'>");
        out.println("<button type='submit' style='background:#27ae60;color:white;padding:8px 16px;border:none;border-radius:4px'>Add</button></form><br>");
        out.println("<table border='1' cellpadding='8' style='border-collapse:collapse'>");
        out.println("<tr style='background:#3498db;color:white'><th>ID</th><th>Name</th><th>City</th><th>Actions</th></tr>");
        for(String[] s:students){
            out.println("<tr><td>"+s[0]+"</td><td>"+s[1]+"</td><td>"+s[2]+"</td><td>");
            out.println("<a href='?action=edit&id="+s[0]+"'><button style='background:#f39c12;color:white;border:none;padding:6px 12px;border-radius:3px'>Edit</button></a> ");
            out.println("<a href='?action=delete&id="+s[0]+"'><button style='background:#e74c3c;color:white;border:none;padding:6px 12px;border-radius:3px'>Delete</button></a>");
            out.println("</td></tr>");
        }
        out.println("</table></body></html>");
    }
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action=req.getParameter("action");
        if("add".equals(action)) students.add(new String[]{String.valueOf(nextId++),req.getParameter("name"),req.getParameter("city")});
        if("update".equals(action)){
            String id=req.getParameter("id");
            for(String[] s:students) if(s[0].equals(id)){s[1]=req.getParameter("name");s[2]=req.getParameter("city");break;}
        }
        res.sendRedirect(req.getContextPath()+"/students");
    }
}
