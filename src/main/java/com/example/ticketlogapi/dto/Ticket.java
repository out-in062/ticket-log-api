package com.example.ticketlogapi.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class Ticket {
    // 馬券記録ID
    private Integer id;
    // 所有ユーザーID
    private Integer userId;
    // 開催日
    private LocalDate raceDate;
    // 競馬場
    private String venue;
    // レース番号
    private Integer raceNo;
    // 券種
    private String betType;
    // メモ
    private String selectionMemo;
    // 購入金額
    private Integer betAmount;
    // 払戻金額
    private Integer payoutAmount;
    // 登録日時
    private LocalDateTime createdAt;
}
