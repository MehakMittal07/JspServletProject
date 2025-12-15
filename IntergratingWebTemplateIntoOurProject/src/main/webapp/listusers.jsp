<jsp:include page="include/header.jsp"/>

<%@ page import="java.util.List" %>
<%@ page import="org.studyeasy.entity.User" %>

<div class="container mt-5">
    <h3>List Users</h3>
    <table class="table table-bordered">
    <thead>
        <th>User Id</th>
        <th>Username</th>
        <th>Email</th>
        <th>Operation(s)</th>
    </thead>
    <tbody>
    <%
    // Ensure casting is safe, even though we know it's a List<User> from the servlet
    Object attribute = request.getAttribute("listusers");
    List<User> listusers = null;
    
    // Safely cast the attribute
    if (attribute instanceof List) {
        listusers = (List<User>) attribute;
    }

    if (listusers != null && !listusers.isEmpty()) {
        for(User _user:listusers){
            out.print("<tr>");
            out.print("<td>"+_user.getUser_id()+"</td>");
            out.print("<td>"+_user.getUsername()+"</td>");
            out.print("<td>"+_user.getEmail()+"</td>");
            out.print("<td> <a href="+request.getContextPath()+"/Site?page=updateuser&user_id="+_user.getUser_id()+
            		"&username="+_user.getUsername()+"&email="+_user.getEmail()+">Update</a>");
            out.print(" | "); 
            out.print("<td> <a href="+request.getContextPath()+"/Site?page=deleteuser&user_id="+_user.getUser_id()+">Delete</a></td>");
        }
    } else {
        out.print("<tr><td colspan='3'>No users found. (Check console for database errors)</td></tr>");
    }
    %>
    </tbody>
    </table>
</div>

<jsp:include page="include/footer.jsp"/>