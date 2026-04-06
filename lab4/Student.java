//java beans

public class Student {
    private String name, faculty;
    private int age;

    public void setName(String name){ this.name = name; }
    public String getName(){ return name; }

    public void setFaculty(String faculty){ this.faculty = faculty; }
    public String getFaculty(){ return faculty; }

    public void setAge(int age){ this.age = age; }
    public int getAge(){ return age; }
}

jsp
<jsp:useBean id="s" class="Student" />
<jsp:setProperty name="s" property="name" value="unique shilpakar"/>
<jsp:setProperty name="s" property="faculty" value="BCA"/>
<jsp:setProperty name="s" property="age" value="21"/>

Name: <jsp:getProperty name="s" property="name"/><br>
Faculty: <jsp:getProperty name="s" property="faculty"/><br>
Age: <jsp:getProperty name="s" property="age"/>