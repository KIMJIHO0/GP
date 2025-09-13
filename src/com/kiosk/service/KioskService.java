package com.kiosk.service;

import com.kiosk.model.*;
import com.kiosk.repo.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

// 주문 처리의 비즈니스 로직 담당
public class KioskService {
    // 상품 저장소 (현재는 메모리 구현)
    private final ProductRepo repo;

    // 기본 생성자: InMemoryProductRepo 사용
    public KioskService() {
        this.repo = new InMemoryProductRepo(); }

    // 다른 저장소를 주입할 수 있는 생성자
    public KioskService(ProductRepo repo) { this.repo = repo; }

    // 메뉴 전체 조회
    public List<Product> menu(){
        return repo.findAll(); }

    // 장바구니에 상품 추가
    public void addItem(Order order, Product p, int qty){
        if(qty <= 0) throw new IllegalArgumentException("수량은 1 이상");
        for (OrderItem oi : order.items){
            if (oi.product.id.equals(p.id)) {
                oi.qty += qty; // 이미 담겨있으면 수량 누적
                return;
            }
        }
        order.items.add(new OrderItem(p, qty));
    }

    // 장바구니에서 항목 삭제
    public void removeItem(Order order, int index){
        if(index<0 || index>=order.items.size()) return;
        order.items.remove(index);
    }

    // 예약 설정
    public void setReservation(Order order, LocalDate d, LocalTime t){
        if(d == null || t == null) throw new IllegalArgumentException("예약시간 필요");
        order.reservation = new Reservation(d,t);
    }

    // 주문 제출 (검증 후 영수증 문자열 반환)
    public String submit(Order order){
        if(order.items.isEmpty()) throw new IllegalStateException("장바구니가 비었습니다");
        if(order.reservation == null) throw new IllegalStateException("예약시간을 설정하세요");
        return "주문번호 " + order.orderId + " / " + order.reservation + " / 합계 " + order.total() + "원";
    }
}
