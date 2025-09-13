package ex; // 패키지 이름. 소스 폴더 경로와 일치해야 함(예: src/ex).

import javax.swing.*;  // Swing UI 구성요소(JButton, JLabel, JFrame 등)
import java.awt.*;     // 레이아웃(BorderLayout, FlowLayout), Font 등
import java.util.concurrent.atomic.AtomicInteger; // 스레드 안전 정수

public class MyFirstSwing2 { // 클래스 정의. 파일명과 동일(대문자 시작 관례).

    public static void main(String[] args) { // 프로그램 진입점. JVM이 가장 먼저 호출.
        // UI는 "EDT(Event Dispatch Thread)"에서 만들어야 안전.
        SwingUtilities.invokeLater(MyFirstSwing2::createAndShow); // 메서드 참조 문법
    }

    private static void createAndShow() { // 같은 클래스에서만 쓰는 정적 메서드.
        JFrame frame = new JFrame("카운터"); // 윈도우(최상위 컨테이너) 생성
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // X 누르면 프로세스 종료

        JLabel label = new JLabel("클릭수 0"); // 텍스트 표시 컴포넌트
        // 글꼴 설정: 기존 폰트에서 굵게(BOLD) + 크기 18pt로 파생
        label.setFont(label.getFont().deriveFont(Font.BOLD, 18f));
        label.setHorizontalAlignment(SwingConstants.CENTER); // 라벨 내부 글자 가운데 정렬

        JButton up = new JButton("Up");     // 증가 버튼
        JButton down = new JButton("Down"); // 감소 버튼

        AtomicInteger count = new AtomicInteger(0); // 상태 저장. int 대신 객체 사용

        // 이벤트 리스너(람다). 버튼 클릭(ActionEvent) 발생 시 실행될 코드
        up.addActionListener(e -> {
            int v = count.incrementAndGet(); // 1 증가 후 값 반환
            label.setText("클릭수 " + v);     // 라벨 텍스트 갱신
        });

        down.addActionListener(e -> {
            int v = Math.max(0, count.decrementAndGet()); // 1 감소. 0 미만 방지
            count.set(v);                                  // 보정값 다시 저장
            label.setText("클릭수 " + v);
        });

        // 두 버튼을 묶을 하위 컨테이너. 흐름 배치(가운데 정렬, 가로 12px, 세로 8px 간격)
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        buttons.add(up);
        buttons.add(down);

        // 프레임 기본 레이아웃은 BorderLayout. 영역별 한 개 컴포넌트 배치.
        frame.setLayout(new BorderLayout(0, 8));      // 수직 간격 8px
        frame.add(label, BorderLayout.CENTER);         // 가운데
        frame.add(buttons, BorderLayout.SOUTH);        // 아래쪽

        frame.pack();                      // 내용물 크기에 맞춰 프레임 자동 맞춤
        frame.setSize(300, frame.getHeight()); // 최소 너비 300으로 보정
        frame.setLocationRelativeTo(null); // 화면 중앙 배치
        frame.setVisible(true);            // 화면에 보이게
    }
}
