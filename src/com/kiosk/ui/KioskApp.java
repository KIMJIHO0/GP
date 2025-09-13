package com.kiosk.ui;

import javax.swing.SwingUtilities;

// 실행 진입점
public class KioskApp {
    public static void main(String[] args) {
        // Swing은 이벤트 디스패치 스레드(EDT)에서 실행해야 함
        SwingUtilities.invokeLater(() -> new KioskFrame().setVisible(true));
    }
}
