package com.restaurant.it210session15bai3.repository;

import com.restaurant.it210session15bai3.model.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

    Page<Order> findByUserId(Long userId, Pageable pageable);

    Page<Order> findByUserIdAndStatus(Long userId, String status, Pageable pageable);
}

//PHẦN A – PHÂN TÍCH & THIẾT KẾ
//1. Input / Output
//Input
//page, size, status, sortBy,direction
//Output
//orders danh sách đơn hàng
//currentPage, totalPages, totalItems, status,sortBy, direction
//2. Giải pháp sử dụng
//Page<T> → chứa dữ liệu + metadata (total pages, total elements)
//Pageable → phân trang (page, size)
//Sort → sắp xếp

//3. Luồng xử lý
//Browser gửi request:
// /orders?page=1&status=DELIVERED&sortBy=createdDate&direction=desc
//Controller nhận params
//truyền xuống Service
// Service
//validate page (>=0)
//validate sort field
//xử lý edge cases
//tạo Pageable
//Repository
//findByUserIdAndStatus(...)
//Controller
//nhận Page<Order>
//add vào Model
//View
//render + pagination UI