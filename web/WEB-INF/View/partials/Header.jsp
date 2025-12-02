<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<header class="header shadow-sm sticky-top bg-white">
  <nav class="navbar navbar-expand-lg navbar-light">
    <div class="container">
      <!-- Logo -->
      <a class="navbar-brand fw-bold text-primary" href="${pageContext.request.contextPath}/">
        BABYBOO<sup>®</sup>
      </a>

      <!-- Toggle (mobile) -->
      <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
              data-bs-target="#navbarLeninn" aria-controls="navbarLeninn"
              aria-expanded="false" aria-label="Toggle navigation">
        <span class="navbar-toggler-icon"></span>
      </button>

      <!-- Menu -->
      <div class="collapse navbar-collapse justify-content-center" id="navbarLeninn">
        <ul class="navbar-nav mb-2 mb-lg-0">
          <li class="nav-item">
            <a class="nav-link active" href="${pageContext.request.contextPath}/">TRANG CHỦ</a>
          </li>

          <!-- Dropdown Sản phẩm -->
          <li class="nav-item dropdown">
  <a class="nav-link dropdown-toggle-custom d-flex align-items-center gap-1" href="#" id="sanPham"
     role="button" data-bs-toggle="dropdown" aria-expanded="false">
    SẢN PHẨM
    <i class="fa-solid fa-angle-down small"></i> <!-- Mũi tên nhỏ bên phải -->
  </a>
  <ul class="dropdown-menu" aria-labelledby="sanPham">
    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/san-pham/ao">Áo</a></li>
    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/san-pham/quan">Quần</a></li>
    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/san-pham/giay">Giày</a></li>
    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/san-pham/phu-kien">Phụ kiện</a></li>
  </ul>
</li>

          <li class="nav-item">
            <a class="nav-link" href="#">GIỚI THIỆU</a>
          </li>
          <li class="nav-item">
            <a class="nav-link" href="${pageContext.request.contextPath}/lien-he">LIÊN HỆ</a>
          </li>
        </ul>
      </div>

      <!-- Icons -->
      <div class="header-icons d-flex align-items-center gap-3">
        <c:choose>
          <c:when test="${not empty sessionScope.user}">
            <a href="${pageContext.request.contextPath}/tai-khoan" class="text-dark">
              <i class="fa-regular fa-user"></i>
            </a>
          </c:when>
          <c:otherwise>
            <a href="${pageContext.request.contextPath}/login" class="text-dark">
              <i class="fa-regular fa-user"></i>
            </a>
          </c:otherwise>
        </c:choose>

        <a href="${pageContext.request.contextPath}/cart" class="text-dark position-relative">
          <i class="fa-solid fa-bag-shopping"></i>
          <span class="badge bg-danger rounded-pill position-absolute top-0 start-100 translate-middle">
            <c:out value="${sessionScope.cartCount != null ? sessionScope.cartCount : 0}" />
          </span>
        </a>
      </div>
    </div>
  </nav>
</header>
