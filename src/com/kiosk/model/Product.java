package com.kiosk.model;

// 메뉴에 등록된 상품 1개를 나타내는 클래스
public class Product {
    // 상품 고유 ID (예: "C1", "F1")
    public final String id;

    // 상품 이름 (예: "아메리카노")
    public final String name;

    // 상품 가격 (원 단위)
    public final int price;

    // 생성자: 상품의 속성을 초기화
    public Product(String id, String name, int price) {
        this.id = id; this.name = name; this.price = price;
    }

    // UI에 표시할 문자열 형태
    @Override public String toString() {
        return name + " (" + price + "원)";
    }
}
