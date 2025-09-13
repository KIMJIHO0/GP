package com.kiosk.ui;

import com.kiosk.model.*;
import com.kiosk.service.KioskService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;

// 실제 화면(UI) 클래스
public class KioskFrame extends JFrame {
    // 서비스 계층 연결
    private final KioskService service = new KioskService();

    // 현재 진행 중인 주문 객체
    private final Order order = new Order();

    // 메뉴 목록 표시 (왼쪽 영역)
    private final DefaultListModel<Product> menuModel = new DefaultListModel<>();
    private final JList<Product> menuList = new JList<>(menuModel);

    // 장바구니 표시 (가운데 영역)
    private final DefaultListModel<OrderItem> cartModel = new DefaultListModel<>();
    private final JList<OrderItem> cartList = new JList<>(cartModel);

    // 수량 입력 (스피너)
    private final JSpinner qtySpinner = new JSpinner(new SpinnerNumberModel(1,1,20,1));

    // 합계 금액 표시
    private final JLabel totalLabel = new JLabel("합계: 0원");

    // 예약 시간 기본값
    private LocalDate resDate = LocalDate.now();
    private LocalTime resTime = LocalTime.now().withSecond(0).withNano(0);

    // 예약 상태 표시 라벨
    private final JLabel reservationLabel = new JLabel("예약시간: 미설정");

    // 생성자: UI 초기화
    public KioskFrame(){
        super("키오스크 주문/예약");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(780, 520);
        setLocationRelativeTo(null);
        initMenu();              // 메뉴 불러오기
        setContentPane(buildUI()); // 화면 구성
        refreshTotals();         // 합계 초기화
    }

    // 메뉴 초기화
    private void initMenu(){
        service.menu().forEach(menuModel::addElement);
        menuList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    // 화면 레이아웃 구성
    private JPanel buildUI(){
        var root = new JPanel(new BorderLayout(10,10));
        root.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        // 좌: 메뉴 영역
        var menuPanel = new JPanel(new BorderLayout(5,5));
        menuPanel.setBorder(BorderFactory.createTitledBorder("메뉴"));
        menuPanel.add(new JScrollPane(menuList), BorderLayout.CENTER);
        var addPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        addPanel.add(new JLabel("수량"));
        addPanel.add(qtySpinner);
        var btnAdd = new JButton("담기");
        btnAdd.addActionListener(e -> onAddToCart());
        addPanel.add(btnAdd);
        menuPanel.add(addPanel, BorderLayout.SOUTH);

        // 중: 장바구니 영역
        var cartPanel = new JPanel(new BorderLayout(5,5));
        cartPanel.setBorder(BorderFactory.createTitledBorder("장바구니"));
        cartPanel.add(new JScrollPane(cartList), BorderLayout.CENTER);
        var cartBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        var btnRemove = new JButton("선택 삭제");
        btnRemove.addActionListener(e -> onRemove());
        cartBtns.add(btnRemove);
        cartPanel.add(cartBtns, BorderLayout.SOUTH);

        // 우: 예약/결제 영역
        var right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setBorder(BorderFactory.createTitledBorder("예약/결제"));

        var resBtn = new JButton("예약시간 설정");
        resBtn.addActionListener(e -> onPickReservation());
        var submitBtn = new JButton("주문하기");
        submitBtn.addActionListener(e -> onSubmit());

        reservationLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        resBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        totalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        submitBtn.setAlignmentX(Component.LEFT_ALIGNMENT);

        right.add(reservationLabel);
        right.add(Box.createVerticalStrut(8));
        right.add(resBtn);
        right.add(Box.createVerticalStrut(20));
        right.add(totalLabel);
        right.add(Box.createVerticalStrut(20));
        right.add(submitBtn);

        // 전체 배치
        var center = new JPanel(new GridLayout(1,3,10,10));
        center.add(menuPanel);
        center.add(cartPanel);
        center.add(right);
        root.add(center, BorderLayout.CENTER);
        return root;
    }

    // 장바구니에 담기
    private void onAddToCart(){
        var sel = menuList.getSelectedValue();
        if(sel == null){ JOptionPane.showMessageDialog(this, "메뉴를 선택하세요"); return; }
        int qty = (Integer) qtySpinner.getValue();
        try {
            service.addItem(order, sel, qty);
            reloadCart();
            refreshTotals();
        } catch (Exception ex){
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // 장바구니 항목 삭제
    private void onRemove(){
        int idx = cartList.getSelectedIndex();
        service.removeItem(order, idx);
        reloadCart();
        refreshTotals();
    }

    // 예약 시간 입력
    private void onPickReservation(){
        String d = JOptionPane.showInputDialog(this, "예약 날짜(YYYY-MM-DD)", resDate.toString());
        if(d == null) return;
        String t = JOptionPane.showInputDialog(this, "예약 시간(HH:MM)", resTime.toString().substring(0,5));
        if(t == null) return;
        try{
            resDate = LocalDate.parse(d);
            resTime = LocalTime.parse(t.length()==5 ? t + ":00" : t);
            service.setReservation(order, resDate, resTime);
            reservationLabel.setText("예약시간: " + resDate + " " + resTime);
        }catch(Exception ex){
            JOptionPane.showMessageDialog(this, "형식 오류. 예) 2025-09-05 / 14:30");
        }
    }

    // 주문 제출
    private void onSubmit(){
        try{
            String receipt = service.submit(order);
            JOptionPane.showMessageDialog(this, receipt);
            order.items.clear();
            order.reservation = null;
            reloadCart();
            reservationLabel.setText("예약시간: 미설정");
            refreshTotals();
        }catch(Exception ex){
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // 장바구니 화면 갱신
    private void reloadCart(){
        cartModel.clear();
        for (OrderItem oi : order.items) cartModel.addElement(oi);
    }

    // 합계 갱신
    private void refreshTotals(){
        totalLabel.setText("합계: " + order.total() + "원");
    }
}
