package com.wwun.practice.order;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Map;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.UUID;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.wwun.practice.order.dto.OrderCreateRequestDTO;
import com.wwun.practice.order.dto.OrderResponseDTO;
import com.wwun.practice.order.entity.Order;
import com.wwun.practice.order.exception.OrderConflictException;
import com.wwun.practice.order.mapper.OrderMapper;
import com.wwun.practice.order.repository.OrderRepository;
import com.wwun.practice.order.service.OrderService;
import com.wwun.practice.order.util.HashUtil;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import tools.jackson.databind.ObjectMapper;

public class Pr{

    // 200. Number of Islands
    // Given an m x n 2D binary grid grid which represents a map of '1's (land) and '0's (water), return the number of islands

    public int numIslands(char[][] grid){
        
        int count = 0;

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == '1'){
                    dfs(grid, i, j);
                    count++;
                }
            }
        }

        return count;

    }

    public void dfs(char[][] grid, int i, int j){

        if(i<0 || i>=grid.length) return;
        if(j<0 || j>=grid[0].length) return;
        if(grid[i][j] != '1') return;

        grid[i][j] = '0';

        dfs(grid, i+1, j);
        dfs(grid, i-1, j);
        dfs(grid, i, j+1);
        dfs(grid, i, j-1);

    }

    // 200. Number of Islands

    // 215. Kth Largest Element in an Array
    // Given an integer array nums and an integer k, return the kth largest element in the array

    public int findKthLargest(int[] nums, int k){

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (first, second) -> first - second
        );

        for(int num : nums){

            pq.add(num);

            if(pq.size()>k){
                pq.poll();
            }

        }

        return pq.peek();
    }

    // 347. Top K Frequent Elements
    // Given an integer array nums and an integer k, return the k most frequent elements, you may return the answer in any order
    
    public int[] topKFrequent(int[] nums, int k) {
        
        Map<Integer, Integer> frecuencies = new HashMap<>();
        
        for(int num : nums){
            frecuencies.put(num, frecuencies.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>(
            (first, second) -> first.getValue() - second.getValue()
        );

        for(Map.Entry<Integer, Integer> pair : frecuencies.entrySet()){
            minHeap.offer(pair);
            if(minHeap.size()>k){
                minHeap.poll();
            }
        }

        int[] response = new int[k];

        for(int i=0; i<k; i++){
            response[i] = minHeap.poll().getKey();            
        }

        return response;

    }
    
}
