<%@ page import="java.sql.*" %>
<table border="1">
<tr><th>ID</th><th>Name</th><th>Address</th><th>Age</th></tr>

<%
Connection con = DriverManager.getConnection(
"jdbc:mysql://localhost:3306/bca","root","");

Statement st = con.createStatement();
ResultSet rs = st.executeQuery("select * from student");

while(rs.next()){
%>
<tr>
<td><%= rs.getInt(1) %></td>
<td><%= rs.getString(2) %></td>
<td><%= rs.getString(3) %></td>
<td><%= rs.getInt(4) %></td>
</tr>
<% } %>
</table>