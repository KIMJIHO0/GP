package com.kiosk.model;

import java.util.*;

// 하나의 주문 전체를 나타내는 클래스
public class Order {
    // 주문 고유번호 (랜덤 생성)
    public final String orderId = UUID.randomUUID().toString().substring(0,8);

    // 장바구니에 담긴 항목들 (OrderItem 리스트)
    public final java.util.List<OrderItem> items = new ArrayList<>();

    // 예약 정보 (날짜 + 시간)
    public Reservation reservation;

    // 주문 전체 합계 (모든 OrderItem의 합계)
    public int total() {
        int sum = 0;
        for (OrderItem oi : items) {
            sum += oi.lineTotal(); // 각 항목 금액을 누적
        }
        return sum;
    }

}
