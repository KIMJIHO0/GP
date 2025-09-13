package com.kiosk.repo;

import com.kiosk.model.Product;
import java.util.List;

// 상품 목록을 가져오는 저장소 인터페이스
public interface ProductRepo {
    // 전체 상품 반환
    List<Product> findAll();
}
