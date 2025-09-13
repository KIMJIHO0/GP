package com.kiosk.model;

import java.time.LocalDate;
import java.time.LocalTime;

// 예약 날짜와 시간을 표현하는 클래스
public class Reservation {
    // 예약 날짜 (예: 2025-09-05)
    public final LocalDate date;

    // 예약 시간 (예: 14:30)
    public final LocalTime time;

    // 생성자: 예약 정보 저장
    public Reservation(LocalDate d, LocalTime t){ this.date=d; this.time=t; }

    // 문자열로 표현
    @Override public String toString(){ return date + " " + time; }
}
