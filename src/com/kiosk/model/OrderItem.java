package com.kiosk.model;

// 장바구니 안에 담긴 "상품 1개 + 수량" 단위를 표현
public class OrderItem {
    // 어떤 상품인지
    public final Product product;

    // 담은 수량
    public int qty;

    // 생성자: 상품과 수량 지정
    public OrderItem(Product p, int q){ this.product=p; this.qty=q; }

    // 합계 계산 (상품 가격 × 수량)
    public int lineTotal(){ return product.price * qty; }

    // 화면에 표시할 문자열
    @Override public String toString(){
        return product.name + " x" + qty + " = " + lineTotal() + "원";
    }
}
