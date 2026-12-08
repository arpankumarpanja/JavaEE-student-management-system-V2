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

    <div class="card m-5 p-5">
        <h1 class="card-title text-center">
            <c:choose>
                <c:when test="${not empty student and student.id > 0}">Edit Student</c:when>
                <c:otherwise>Register New Student</c:otherwise>
            </c:choose>
        </h1>
        <div class="card-body">
            <form action="${pageContext.request.contextPath}/students" method="post">
                <div class="mb-3">
                    <c:if test="${not empty student and student.id > 0}">
                        <input type="text" required readonly name="id" value="<c:out value='${student.id}' />" />
                    </c:if>
                </div>
                <div class="mb-3">
                    <label for="name" class="form-label">Name:</label>
                    <input type="text" class="form-control" id="name" name="name" required value="<c:out value='${student.name}' />">
                </div>
                <div class="mb-3">
                    <label for="email" class="form-label">Email:</label>
                    <input type="email" class="form-control" id="email" name="email" required value="<c:out value='${student.email}' />">
                </div>
                <button type="submit" class="btn btn-primary">Submit</button>
            </form>
        </div>
    </div>
    <!-- Option 1: Bootstrap Bundle with Popper -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
</body>
</html>