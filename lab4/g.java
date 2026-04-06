<%
int a = Integer.parseInt(request.getParameter("n1"));
int b = Integer.parseInt(request.getParameter("n2"));
out.println("Sum = " + (a+b));
%>

<form action="add.jsp">
    Enter A: <input type="text" name="n1"><br>
    Enter B: <input type="text" name="n2"><br>
    <input type="submit" value="Add">
</form>