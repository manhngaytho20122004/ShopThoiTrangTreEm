<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>


<!-- ========== SLIDER ========== -->
<section id="hero-slider" class="carousel slide" data-bs-ride="carousel" data-bs-interval="4000">
  <div class="carousel-inner">
    <div class="carousel-item active">
      <img src="<%= request.getContextPath() %>/assets/images/slide1.jpg" class="d-block w-100" alt="Slide 1">
    </div>
    <div class="carousel-item">
      <img src="<%= request.getContextPath() %>/assets/images/slide2.jpg" class="d-block w-100" alt="Slide 2">
    </div>
    <div class="carousel-item">
      <img src="<%= request.getContextPath() %>/assets/images/slide3.jpg" class="d-block w-100" alt="Slide 3">
    </div>
  </div>

  <!-- Nút điều hướng -->
  <button class="carousel-control-prev" type="button" data-bs-target="#hero-slider" data-bs-slide="prev">
    <span class="carousel-control-prev-icon" aria-hidden="true"></span>
    <span class="visually-hidden">Previous</span>
  </button>
  <button class="carousel-control-next" type="button" data-bs-target="#hero-slider" data-bs-slide="next">
    <span class="carousel-control-next-icon" aria-hidden="true"></span>
    <span class="visually-hidden">Next</span>
  </button>
</section>

<!-- ========== DANH MỤC SẢN PHẨM ========== -->
<section class="category-section py-5 bg-light">
  <div class="container text-center">
    <h3 class="fw-bold mb-4 text-uppercase section-title">Danh mục sản phẩm</h3>
    <div class="row g-4">
      <div class="col-6 col-md-3">
        <div class="category-card p-3 shadow-sm rounded bg-white">
          <img src="<%= request.getContextPath() %>/assets/images/ao.jpg" class="img-fluid rounded mb-2" alt="Áo">
          <h6 class="text-uppercase mt-2">Áo</h6>
        </div>
      </div>
      <div class="col-6 col-md-3">
        <div class="category-card p-3 shadow-sm rounded bg-white">
          <img src="<%= request.getContextPath() %>/assets/images/quan.jpg" class="img-fluid rounded mb-2" alt="Quần">
          <h6 class="text-uppercase mt-2">Quần</h6>
        </div>
      </div>
      <div class="col-6 col-md-3">
        <div class="category-card p-3 shadow-sm rounded bg-white">
          <img src="<%= request.getContextPath() %>/assets/images/giay.jpg" class="img-fluid rounded mb-2" alt="Giày">
          <h6 class="text-uppercase mt-2">Giày</h6>
        </div>
      </div>
      <div class="col-6 col-md-3">
        <div class="category-card p-3 shadow-sm rounded bg-white">
          <img src="<%= request.getContextPath() %>/assets/images/phukien.jpg" class="img-fluid rounded mb-2" alt="Phụ kiện">
          <h6 class="text-uppercase mt-2">Phụ kiện</h6>
        </div>
      </div>
    </div>
  </div>
</section>

<!-- ========== SẢN PHẨM MỚI ========== -->
<section class="new-products py-5">
  <div class="container">
    <h3 class="fw-bold mb-4 text-uppercase text-center section-title">Sản phẩm mới</h3>
    <div class="row g-4">
      <c:forEach var="sp" items="${sanPhamMoi}">
        <div class="col-6 col-md-3">
          <div class="product-card text-center p-3 border rounded shadow-sm bg-white h-100">
            <img src="${sp.image}" class="img-fluid mb-2" alt="${sp.ten}">
            <h6 class="text-truncate">${sp.ten}</h6>
            <p class="text-danger fw-bold mb-0">${sp.gia}₫</p>
          </div>
        </div>
      </c:forEach>
    </div>
  </div>
</section>

<!-- ========== SẢN PHẨM BÁN CHẠY ========== -->
<section class="best-sellers py-5 bg-light">
  <div class="container">
    <h3 class="fw-bold mb-4 text-uppercase text-center section-title">Sản phẩm bán chạy</h3>
    <div class="row g-4">
      <c:forEach var="sp" items="${sanPhamBanChay}">
        <div class="col-6 col-md-3">
          <div class="product-card text-center p-3 border rounded shadow-sm bg-white h-100">
            <img src="${sp.image}" class="img-fluid mb-2" alt="${sp.ten}">
            <h6 class="text-truncate">${sp.ten}</h6>
            <p class="text-danger fw-bold mb-0">${sp.gia}₫</p>
          </div>
        </div>
      </c:forEach>
    </div>
  </div>
</section>
