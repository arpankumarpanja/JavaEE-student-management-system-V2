<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student List</title> 
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
</head>
<body>
    <div class="card m-5 p-5 border border-primary rounded">
        <!-- CORRECT -->
        <c:if test="${not empty successMessage}">
            <!-- Flexbox container to position the toast on the top-right or center of your screen -->
            <div class="position-fixed top-0 end-0 p-3" style="z-index: 11">
                <div class="toast align-items-center text-white bg-success border-0 show" role="alert" aria-live="assertive" aria-atomic="true" data-bs-delay="3000">
                    <div class="d-flex"><div class="toast-body"><strong>Success!</strong> ${successMessage}</div>
                        <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast" aria-label="Close"></button>
                    </div>
                </div>
            </div>
        </c:if>

        <c:if test="${not empty errorMessage}">
            <!-- Flexbox container to position the toast on the top-right or center of your screen -->
            <div class="position-fixed top-0 end-0 p-3" style="z-index: 11">
                <div class="toast align-items-center text-white bg-danger border-0 show" role="alert" aria-live="assertive" aria-atomic="true" data-bs-delay="3000">
                    <div class="d-flex"><div class="toast-body"><strong>Error!</strong> ${errorMessage}</div>
                        <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast" aria-label="Close"></button>
                    </div>
                </div>
            </div>
        </c:if>



        <div class="card-body">
            <h1 class="card-title text-center">Student List</h1>

            <%-- <c:url> automatically prepends the Tomcat context path (e.g., /student-crud) --%>
            <c:url var="createStudentUrl" value="/students">
                <c:param name="perform" value="create" />
            </c:url>
            <!-- http://localhost:8092/student-crud/students?action=new -->
            <a class="btn btn-primary" href="${createStudentUrl}">+ Add New Student</a>
        </div>

    

        <div class="card-body">
            <c:choose>
                <%-- Check if the "studentList" attribute sent by StudentServlet is empty --%>
                <c:when test="${empty studentList}">
                    <p class="empty">No students registered yet. Click "Add New Student" to create the first record.</p>
                </c:when>

                <c:otherwise>
                    <table class="table table-striped table-hover">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Email</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="student" items="${studentList}">
                                <tr>
                                    <td>${student.id}</td>
                                    <td>${student.name}</td>
                                    <td>${student.email}</td>
                                    <td>
                                        <a class="btn btn-warning" href="students?perform=edit&id=${student.id}">Edit</a>
                                        <a class="btn btn-danger" href="students?perform=delete&id=${student.id}" onclick="return confirm('Are you sure you want to delete this student?')">Delete</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:otherwise>
            </c:choose>
        </div>

    </div>
    <!-- Option 1: Bootstrap Bundle with Popper -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
</body>
</html>