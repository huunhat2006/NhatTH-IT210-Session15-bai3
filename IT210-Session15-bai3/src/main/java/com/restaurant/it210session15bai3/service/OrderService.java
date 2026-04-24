package com.restaurant.it210session15bai3.service;

import com.restaurant.it210session15bai3.model.Order;
import com.restaurant.it210session15bai3.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    private final List<String> ALLOWED_SORT_FIELDS = Arrays.asList("createdDate", "totalAmount");

    public Page<Order> getOrders(Long userId,
                                 int page,
                                 int size,
                                 String status,
                                 String sortBy,
                                 String direction) {

        if (page < 0) {
            page = 0;
        }

        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            sortBy = "createdDate";
        }

        Sort sort = direction.equalsIgnoreCase("asc") ?
                Sort.by(sortBy).ascending() :
                Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Order> result;

        if (status == null || status.equalsIgnoreCase("ALL")) {
            result = orderRepository.findByUserId(userId, pageable);
        } else {
            result = orderRepository.findByUserIdAndStatus(userId, status, pageable);
        }

        if (page >= result.getTotalPages() && result.getTotalPages() > 0) {
            pageable = PageRequest.of(result.getTotalPages() - 1, size, sort);

            if (status == null || status.equalsIgnoreCase("ALL")) {
                result = orderRepository.findByUserId(userId, pageable);
            } else {
                result = orderRepository.findByUserIdAndStatus(userId, status, pageable);
            }
        }

        return result;
    }
}