<%-- 
    Document   : _Layout
    Created on : Nov 5, 2025, 9:13:52 AM
    Author     : luong
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600&display=swap" rel="stylesheet">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
<link rel="stylesheet" href="<%= request.getContextPath() %>/assets/main.css">
<link rel="stylesheet" href="<%= request.getContextPath() %>/assets/header.css">
<link rel="stylesheet" href="<%= request.getContextPath() %>/assets/footer.css">
<link rel="stylesheet" href="<%= request.getContextPath() %>/assets/trangchu.css">



<title>JSP Page</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </head>
    <body>
       <%-- Header --%>
    <jsp:include page="partials/Header.jsp" />

    <%-- Đây là phần tương đương RenderBody() --%>
    <div class="main-content">
        <jsp:include page="${bodyPage}" />
    </div>

    <%-- Footer --%>
    <jsp:include page="partials/Footer.jsp" />
    </body>
</html>
