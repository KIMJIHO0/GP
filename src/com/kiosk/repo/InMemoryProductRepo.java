package com.kiosk.repo;

import com.kiosk.model.Product;
import java.util.List;

// 메모리에 하드코딩된 상품 목록 제공 (학습/테스트용)
public class InMemoryProductRepo implements ProductRepo {
    // 실제 메뉴 데이터
    private final List<Product> products = List.of(
            new Product("C1","아메리카노", 2000),
            new Product("C2","라떼",       3000),
            new Product("F1","치즈케이크", 4500),
            new Product("F2","샌드위치",   5200),
            new Product("A2","아이스크림",7000)
    );

    // 인터페이스 메서드 구현: 전체 상품 반환
    @Override public List<Product> findAll(){ return products; }
}

